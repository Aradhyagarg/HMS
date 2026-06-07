package com.hms.user.userms.jwt;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.hms.user.userms.dto.userDTO;
import com.hms.user.userms.exception.HmsException;
import com.hms.user.userms.services.UserService;
import java.util.Collections;

@Service
public class MyUserDetailsService implements UserDetailsService{

    @Autowired
    private UserService userService;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        try{
            userDTO dto = userService.getUser(email);
            return new CustomUserDetails(dto.getId(), dto.getEmail(), dto.getEmail(), dto.getPassword(), dto.getRole(), dto.getName(), dto.getProfileId(), dto.getSpecialization(), Collections.emptyList());
        }catch(HmsException e){
            e.printStackTrace();
            throw new UsernameNotFoundException("User Not Found");
        }
    }

}