package com.hms.user.userms.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hms.user.userms.clients.ProfileClient;
import com.hms.user.userms.dto.Roles;
import com.hms.user.userms.dto.userDTO;
import com.hms.user.userms.entity.User;
import com.hms.user.userms.exception.HmsException;
import com.hms.user.userms.repository.UserRepository;
import com.hms.user.userms.repository.OtpVerificationRepository;
import com.hms.user.userms.entity.OtpVerification;
import java.time.LocalDateTime;
import java.util.Random;
import java.util.UUID;

@Service("userService")
@Transactional
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private ApiService apiService;

    @Autowired
    private ProfileClient profileClient;

    @Autowired
    private OtpVerificationRepository otpRepository;

    @Autowired
    private EmailService emailService;
    
    @Override
    public void registerUser(userDTO userDTO) throws HmsException {
        Optional<User> opt = userRepository.findByEmail(userDTO.getEmail());
        if(opt.isPresent()){
            throw new HmsException("USER_ALREADY_EXISTS");
        }
        userDTO.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        
        Long profileId = null;
        if(userDTO.getRole().equals(Roles.DOCTOR)){
            profileId = profileClient.addDoctor(userDTO); 
        }else if(userDTO.getRole().equals(Roles.PATIENT)){
            profileId = profileClient.addPatient(userDTO); 
        }
        userDTO.setProfileId(profileId);
        User user = userDTO.toEntity();
        user.setSpecialization(userDTO.getSpecialization());
        userRepository.save(user);
    }

    @Override
    public userDTO loginUser(userDTO userDTO) throws HmsException {
        User user = userRepository.findByEmail(userDTO.getEmail()).orElseThrow(() -> new HmsException("USER_NOT_FOUND"));
        if(!passwordEncoder.matches(userDTO.getPassword(), user.getPassword())){
            throw new HmsException("INVALID CREDENTIALS");
        }
        user.setPassword(null);
        return user.toDTO();
    }

    @Override
    public userDTO getUserId(Long id) throws HmsException {
        // TODO Auto-generated method stub
        return userRepository.findById(id).orElseThrow(() -> new HmsException("USER NOT FOUND")).toDTO();
    }

    @Override
    public void updateUser(userDTO userDTO) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateUser'");
    }

    @Override
    public userDTO getUser(String email) throws HmsException {
        return userRepository.findByEmail(email).orElseThrow(() -> new HmsException("USER_NOT_FOUND")).toDTO();
    }

    @Override
    public void initiatePasswordReset(String email) throws HmsException {
        userRepository.findByEmail(email).orElseThrow(() -> new HmsException("USER_NOT_FOUND"));
        
        // Generate secure random UUID token
        String token = UUID.randomUUID().toString();
        
        // Cleanup any existing OTPs/Tokens for this email
        otpRepository.findByEmail(email).ifPresent(existing -> otpRepository.delete(existing));
        
        OtpVerification newOtp = new OtpVerification();
        newOtp.setEmail(email);
        newOtp.setOtpCode(token); // Store UUID inside otpCode column
        newOtp.setExpiryTime(LocalDateTime.now().plusMinutes(15));
        otpRepository.save(newOtp);
        
        // Construct clickable reset URL
        String resetUrl = "http://localhost:3000/reset-password?token=" + token;
        
        // Send Email
        emailService.sendSimpleEmail(
            email, 
            "HMS System - Secure Password Reset Link", 
            "Hello,\n\nYou requested a password reset for your Hospital Management System account.\n" +
            "Please click the secure link below to reset your password:\n\n" +
            resetUrl + "\n\n" +
            "This link will expire in 15 minutes.\nIf you did not make this request, you can safely ignore this email."
        );
    }

    @Override
    public void resetPassword(String token, String newPassword) throws HmsException {
        OtpVerification otpData = otpRepository.findByOtpCode(token)
            .orElseThrow(() -> new HmsException("TOKEN_NOT_FOUND_OR_EXPIRED"));
            
        if (otpData.getExpiryTime().isBefore(LocalDateTime.now())) {
            otpRepository.delete(otpData);
            throw new HmsException("TOKEN_EXPIRED");
        }
        
        String email = otpData.getEmail();
        User user = userRepository.findByEmail(email).orElseThrow(() -> new HmsException("USER_NOT_FOUND"));
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
        
        // Cleanup token after successful reset
        otpRepository.delete(otpData);
    }
}
