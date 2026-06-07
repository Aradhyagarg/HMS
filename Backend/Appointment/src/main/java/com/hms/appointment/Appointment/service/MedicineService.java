package com.hms.appointment.Appointment.service;

import com.hms.appointment.Appointment.dto.MedicineDTO;
import com.hms.appointment.Appointment.exception.HmsException;

import java.util.List;

public interface MedicineService {
    public Long saveMedicine(MedicineDTO request) throws HmsException;
    public List<MedicineDTO> saveAllMedicine(List<MedicineDTO> requestList) throws HmsException;
    public List<MedicineDTO> getAllMedicineByPrescriptionId(Long prescriptionId) throws HmsException;
}
