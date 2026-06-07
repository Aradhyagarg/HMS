package com.hms.appointment.Appointment.service;

import com.hms.appointment.Appointment.dto.ApRecordDTO;
import com.hms.appointment.Appointment.exception.HmsException;

public interface ApRecordService {
    public Long createApRecord(ApRecordDTO request) throws HmsException;
    public void updateApiRecord(ApRecordDTO request) throws HmsException;
    public ApRecordDTO getApRecordByAppointmentById(Long appointmentId) throws HmsException;
    public ApRecordDTO getApRecordDetailsByAppointmentId(Long appointmentId) throws HmsException;
    public ApRecordDTO getApRecordById(Long recordId) throws HmsException;
}
