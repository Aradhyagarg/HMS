package com.hms.appointment.Appointment.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.hms.appointment.Appointment.dto.AppointmentDTO;
import com.hms.appointment.Appointment.dto.AppointmentDetails;
import com.hms.appointment.Appointment.exception.HmsException;
import com.hms.appointment.Appointment.service.AppointmentService;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/appointment")
@Validated
@CrossOrigin
public class AppointmentAPI {

    @Autowired
    private AppointmentService appointmentService;

    @PostMapping("/schedule")
    public ResponseEntity<Long> scheduleAppointment(@RequestBody AppointmentDTO appointmentDTO) throws HmsException {
        return new ResponseEntity<>(appointmentService.scheduleAppointment(appointmentDTO), HttpStatus.CREATED);
    }

    @PostMapping("/book-smart")
    public ResponseEntity<Long> bookSmartAppointment(@RequestBody com.hms.appointment.Appointment.dto.SmartBookingRequest request) throws HmsException {
        return new ResponseEntity<>(appointmentService.bookSmartAppointment(request), HttpStatus.CREATED);
    }

    @PutMapping("/cancel/{appointmentId}")
    public ResponseEntity<String> cancelAppointment(@PathVariable Long appointmentId) throws HmsException {
        appointmentService.cancelAppointment(appointmentId);
        return new ResponseEntity<>("Appointment Cancelled", HttpStatus.OK);
    }

    @GetMapping("/get/{appointmentId}")
    public ResponseEntity<AppointmentDTO> getAppointmentDetails(@PathVariable Long appointmentId) throws HmsException {
        return new ResponseEntity<>(appointmentService.getAppointmentDetails(appointmentId), HttpStatus.OK);
    }

    @GetMapping("/get/details/{appointmentId}")
    public ResponseEntity<AppointmentDetails> getAppointmentDetailsWithName(@PathVariable Long appointmentId) throws HmsException {
        return new ResponseEntity<>(appointmentService.getAppointmentDetailsWithName(appointmentId), HttpStatus.OK);
    }

    @GetMapping("/all")
    public ResponseEntity<java.util.List<AppointmentDTO>> getAllAppointments() throws HmsException {
        return new ResponseEntity<>(appointmentService.getAllAppointments(), HttpStatus.OK);
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<java.util.List<AppointmentDTO>> getPatientAppointments(@PathVariable Long patientId) throws HmsException {
        return new ResponseEntity<>(appointmentService.getPatientAppointments(patientId), HttpStatus.OK);
    }

    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<java.util.List<AppointmentDTO>> getDoctorAppointments(@PathVariable Long doctorId) throws HmsException {
        return new ResponseEntity<>(appointmentService.getDoctorAppointments(doctorId), HttpStatus.OK);
    }

    @GetMapping("/doctor/{doctorId}/performance")
    public ResponseEntity<com.hms.appointment.Appointment.dto.PerformanceDTO> getDoctorPerformance(@PathVariable Long doctorId) throws HmsException {
        return new ResponseEntity<>(appointmentService.getDoctorPerformance(doctorId), HttpStatus.OK);
    }

    @GetMapping("/getAllByPatient/{patientId}")
    public ResponseEntity<List<AppointmentDetails>> getAllAppointmentsByPatientId(@PathVariable Long patientId) throws HmsException {
        return new ResponseEntity<>(
            appointmentService.getAllAppointmentsByPatientId(patientId),
            HttpStatus.OK);
    }

    @GetMapping("/getAllByDoctor/{doctorId}")
    public ResponseEntity<List<AppointmentDetails>> getAllAppointmentsByDoctorId(@PathVariable Long doctorId) throws HmsException {
        return new ResponseEntity<>(
            appointmentService.getAllAppointmentsByDoctorId(doctorId),
            HttpStatus.OK
        );
    }

    @GetMapping("/all/details")
    public ResponseEntity<List<AppointmentDetails>> getAllAppointmentsDetailed() throws HmsException {
        return new ResponseEntity<>(appointmentService.getAllAppointmentsDetailed(), HttpStatus.OK);
    }
}
