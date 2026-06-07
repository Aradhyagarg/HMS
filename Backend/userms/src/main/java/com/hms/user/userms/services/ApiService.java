package com.hms.user.userms.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.hms.user.userms.dto.Roles;
import com.hms.user.userms.dto.userDTO;

import reactor.core.publisher.Mono;

@Service
public class ApiService {
    @Autowired
    private WebClient.Builder webClient;

    public Mono<Long> addProfile(userDTO userDTO){
        if(userDTO.getRole().equals(Roles.DOCTOR)){
            return webClient.build().post().uri("http://localhost:9100/profile/doctor/add").bodyValue(userDTO).retrieve().bodyToMono(Long.class);
        }else if(userDTO.getRole().equals(Roles.PATIENT)){
            return webClient.build().post().uri("http://localhost:9100/profile/patient/add").bodyValue(userDTO).retrieve().bodyToMono(Long.class);
        }else{
            return Mono.empty();
        }
    }
}