package com.hrms.ProfileMs.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hrms.ProfileMs.dto.DoctorDTO;
import com.hrms.ProfileMs.dto.DoctorDropdown;
import com.hrms.ProfileMs.exception.HmsException;
import com.hrms.ProfileMs.service.DoctorService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@Validated
@CrossOrigin
@RequestMapping("/profile/doctor")
public class DoctorAPI {

    @Autowired
    private DoctorService doctorService;

    @PostMapping("/add")
    public ResponseEntity<Long> addDoctor(@RequestBody DoctorDTO doctorDTO) throws HmsException {
        //TODO: process POST request
        return new ResponseEntity<>(doctorService.addDoctor(doctorDTO), HttpStatus.CREATED);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<DoctorDTO> getDoctorById(@PathVariable Long id) throws HmsException {
        return new ResponseEntity<>(doctorService.getDoctorById(id), HttpStatus.OK);
    }

    @PutMapping("/update")
    public ResponseEntity<DoctorDTO> updateDoctor(@RequestBody DoctorDTO doctorDTO) throws HmsException {
        return new ResponseEntity<>(doctorService.updateDoctor(doctorDTO), HttpStatus.OK);
    }

    @GetMapping("/all")
    public ResponseEntity<java.util.List<DoctorDTO>> getAllDoctors() throws HmsException {
        return new ResponseEntity<>(doctorService.getAllDoctors(), HttpStatus.OK);
    }

    @GetMapping("/exists/{id}")
    public ResponseEntity<Boolean> doctorExists(@PathVariable Long id) throws HmsException {
        return new ResponseEntity<>(doctorService.DoctorExists(id), HttpStatus.OK);
    }

    @GetMapping("/specialization/{specialization}")
    public ResponseEntity<java.util.List<DoctorDTO>> getDoctorsBySpecialization(@PathVariable String specialization) throws HmsException {
        return new ResponseEntity<>(doctorService.getDoctorsBySpecialization(specialization), HttpStatus.OK);
    }

    @PutMapping("/availability/{id}")
    public ResponseEntity<DoctorDTO> toggleAvailability(@PathVariable Long id, @org.springframework.web.bind.annotation.RequestParam Boolean status) throws HmsException {
        return new ResponseEntity<>(doctorService.toggleAvailability(id, status), HttpStatus.OK);
    }

    @GetMapping("/dropdown")
    public ResponseEntity<List<DoctorDropdown>> getDoctorDropdown() throws HmsException{
        return new ResponseEntity<>(doctorService.getDoctorsDropDowns(), HttpStatus.OK);
    }
    
}
