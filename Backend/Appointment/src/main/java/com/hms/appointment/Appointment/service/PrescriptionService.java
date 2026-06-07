package com.hms.appointment.Appointment.service;

import com.hms.appointment.Appointment.dto.PrescriptionDTO;
import com.hms.appointment.Appointment.exception.HmsException;

public interface PrescriptionService {
    public Long savePrescription(PrescriptionDTO request) throws HmsException;
    public PrescriptionDTO getPrescriptionByAppointmentId(Long appointmentId) throws HmsException;
    public PrescriptionDTO getPrescriptionById(Long prescriptionId) throws HmsException;
}
