package com.hms.appointment.Appointment.api;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hms.appointment.Appointment.dto.ApRecordDTO;
import com.hms.appointment.Appointment.exception.HmsException;
import com.hms.appointment.Appointment.service.ApRecordService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;




@RestController
@RequestMapping("/appointment/report")
@Validated
@CrossOrigin
@RequiredArgsConstructor
public class ApRecordAPI {
    private final ApRecordService apRecordService;

    @PostMapping("/create")
    public ResponseEntity<Long> createAppointmentRecords(@RequestBody ApRecordDTO request) throws HmsException {
        //TODO: process POST request
        return new ResponseEntity<>(apRecordService.createApRecord(request), HttpStatus.CREATED);
    }

    @PutMapping("/update")
    public ResponseEntity<String> updateAppointmentRecords(@RequestBody ApRecordDTO request) throws HmsException {
        //TODO: process PUT request
        apRecordService.updateApiRecord(request);
        return new ResponseEntity<>("Appointment Report Update", HttpStatus.OK);
        //return entity;
    }

    @GetMapping("/getByAppointmentId/{appointmentId}")
    public ResponseEntity<ApRecordDTO> getAppointmentRecordsByAppointmentById(@PathVariable Long appointmentId) throws HmsException {
        return new ResponseEntity<>(apRecordService.getApRecordByAppointmentById(appointmentId), HttpStatus.OK);
    }

    @GetMapping("getById/{recordId}")
    public ResponseEntity<ApRecordDTO> getAppointmentRecordsById(@PathVariable Long recordId) throws HmsException {
        return new ResponseEntity<>(apRecordService.getApRecordById(recordId), HttpStatus.OK);
    }
}
