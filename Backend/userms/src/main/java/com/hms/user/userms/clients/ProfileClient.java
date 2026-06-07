package com.hms.user.userms.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.hms.user.userms.dto.userDTO;

@FeignClient(name="ProfileMS", configuration = com.hms.user.userms.config.FeignClientInterceptor.class)
public interface ProfileClient {
   @PostMapping("/profile/doctor/add")
   Long addDoctor(@RequestBody userDTO userDTO);
   @PostMapping("/profile/patient/add")
   Long addPatient(@RequestBody userDTO userDTO);
}
