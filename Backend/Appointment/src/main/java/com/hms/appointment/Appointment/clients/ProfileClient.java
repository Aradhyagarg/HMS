package com.hms.appointment.Appointment.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.hms.appointment.Appointment.config.FeignClientInterceptor;
import com.hms.appointment.Appointment.dto.DoctorDTO;
import com.hms.appointment.Appointment.dto.PatientDTO;

@FeignClient(name="ProfileMS", configuration = FeignClientInterceptor.class)
public interface ProfileClient {
    @GetMapping("/profile/doctor/exists/{id}")
    Boolean profileDoctorExists(@PathVariable("id") Long id);
    @GetMapping("/profile/patient/exists/{id}")
    Boolean profilePatientExists(@PathVariable("id") Long id);
    @GetMapping("/profile/patient/get/{id}")
    PatientDTO getPatientById(@PathVariable("id") Long id);
    @GetMapping("/profile/doctor/get/{id}")
    DoctorDTO getDoctorById(@PathVariable("id") Long id);
    @GetMapping("/profile/doctor/specialization/{specialization}")
    java.util.List<DoctorDTO> getDoctorsBySpecialization(@PathVariable("specialization") String specialization);
}
