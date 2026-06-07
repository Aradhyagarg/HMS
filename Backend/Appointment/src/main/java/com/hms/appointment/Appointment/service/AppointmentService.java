package com.hms.appointment.Appointment.service;

import java.util.List;

import com.hms.appointment.Appointment.dto.AppointmentDTO;
import com.hms.appointment.Appointment.dto.AppointmentDetails;
import com.hms.appointment.Appointment.exception.HmsException;

public interface AppointmentService {
    Long scheduleAppointment(AppointmentDTO appointmentDTO) throws HmsException;
    Long bookSmartAppointment(com.hms.appointment.Appointment.dto.SmartBookingRequest request) throws HmsException;
    void cancelAppointment(Long appointmentId) throws HmsException;
    void completeAppointment(Long appointmentId) throws HmsException;
    void rescheduleAppointment(Long appointmentId, String newDateTime) throws HmsException;
    AppointmentDTO getAppointmentDetails(Long appointmentId) throws HmsException;
    AppointmentDetails getAppointmentDetailsWithName(Long appointmentId) throws HmsException;
    java.util.List<AppointmentDTO> getAllAppointments() throws HmsException;
    java.util.List<AppointmentDTO> getPatientAppointments(Long patientId) throws HmsException;
    java.util.List<AppointmentDTO> getDoctorAppointments(Long doctorId) throws HmsException;
    com.hms.appointment.Appointment.dto.PerformanceDTO getDoctorPerformance(Long doctorId) throws HmsException;
    List<AppointmentDetails> getAllAppointmentsByPatientId(Long patientId) throws HmsException;
    List<AppointmentDetails> getAllAppointmentsByDoctorId(Long doctorId) throws HmsException;
    List<AppointmentDetails> getAllAppointmentsDetailed() throws HmsException;
}