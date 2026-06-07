package com.hms.user.userms.api;

import org.springframework.web.bind.annotation.RestController;

import com.hms.user.userms.dto.LoginDTO;
import com.hms.user.userms.dto.ResponseDTO;
import com.hms.user.userms.dto.ResetPasswordRequest;
import com.hms.user.userms.dto.userDTO;
import com.hms.user.userms.exception.HmsException;
import com.hms.user.userms.jwt.JwtUtil;
import com.hms.user.userms.services.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;




@RestController
@RequestMapping("/user")
@Validated
@CrossOrigin
public class UserAPI {
    @Autowired
    private UserService userService;

    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<ResponseDTO> registerUser(@RequestBody @Valid userDTO userDTO) throws HmsException {
        //TODO: process POST request
        userService.registerUser(userDTO);
        return new ResponseEntity<>(new ResponseDTO("Account created"), HttpStatus.CREATED);
    }

    /*@PostMapping("/login")
    public ResponseEntity<userDTO> loginUser(@RequestBody userDTO userDTO) throws HmsException {
        //TODO: process POST request
        return new ResponseEntity<>(userService.loginUser(userDTO), HttpStatus.OK);
    }*/
    
    @PostMapping("/login")
    public ResponseEntity<String> loginUser(
        @RequestBody LoginDTO loginDTO) throws HmsException {
        //TODO: process POST request
        try {
            authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                    loginDTO.getEmail(),
                    loginDTO.getPassword()
                )
            );
        }catch(AuthenticationException e){
            throw new HmsException("INVALID_CREDENTIALS");
        }
        final UserDetails userDetails=userDetailsService.loadUserByUsername(loginDTO.getEmail());
        //return new ResponseEntity<>(userService.loginUser(userDTO), HttpStatus.OK);
        final String jwt=jwtUtil.generateToken(userDetails);
        return new ResponseEntity<>(jwt, HttpStatus.OK);
    }
    
    @PostMapping("/forgot-password")
    public ResponseEntity<ResponseDTO> forgotPassword(@RequestBody LoginDTO request) throws HmsException {
        userService.initiatePasswordReset(request.getEmail());
        return new ResponseEntity<>(new ResponseDTO("Reset link sent successfully"), HttpStatus.OK);
    }

    @PostMapping("/reset-password")
    public ResponseEntity<ResponseDTO> resetPassword(@RequestBody ResetPasswordRequest resetReq) throws HmsException {
        userService.resetPassword(resetReq.getToken(), resetReq.getNewPassword());
        return new ResponseEntity<>(new ResponseDTO("Password reset successful"), HttpStatus.OK);
    }

    @GetMapping("/test")
    public ResponseEntity<String> test() {
        return new ResponseEntity<>("Test", HttpStatus.OK);
    }
    
}
