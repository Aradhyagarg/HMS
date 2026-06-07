package com.hms.appointment.Appointment.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.hms.appointment.Appointment.dto.DoctorDTO;
import com.hms.appointment.Appointment.dto.PatientDTO;

import reactor.core.publisher.Mono;

@Service
public class ApService {
    @Autowired
    private WebClient.Builder webClient;

    public Mono<Boolean> profileDoctorExists(Long id){
        return webClient.build().get().uri("http://localhost:9100/profile/doctor/exists/" + id).retrieve().bodyToMono(Boolean.class);
    }
    public Mono<Boolean> profilePatientExists(Long id){
        return webClient.build().get().uri("http://localhost:9100/profile/patient/exists/" + id).retrieve().bodyToMono(Boolean.class);
    }

    public Mono<PatientDTO> getPatientById(Long id){
        return webClient.build().get().uri("http://localhost:9100/profile/patient/get/" + id).retrieve().bodyToMono(PatientDTO.class);
    }

    public Mono<DoctorDTO> getDoctorById(Long id){
        return webClient.build().get().uri("http://localhost:9100/profile/doctor/get/" + id).retrieve().bodyToMono(DoctorDTO.class);
    }

    public Mono<java.util.List<DoctorDTO>> getDoctorsBySpecialization(String specialization) {
        return webClient.build().get()
            .uri("http://localhost:9100/profile/doctor/specialization/" + specialization)
            .retrieve()
            .bodyToFlux(DoctorDTO.class)
            .collectList();
    }
}