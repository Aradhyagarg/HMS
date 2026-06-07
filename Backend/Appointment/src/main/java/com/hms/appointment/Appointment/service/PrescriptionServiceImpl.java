package com.hms.appointment.Appointment.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hms.appointment.Appointment.dto.PrescriptionDTO;
import com.hms.appointment.Appointment.exception.HmsException;
import com.hms.appointment.Appointment.repository.PrescriptionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class PrescriptionServiceImpl implements PrescriptionService {
    private final PrescriptionRepository prescriptionRepository;

    private final MedicineService medicineService;

    @Override
    public Long savePrescription(PrescriptionDTO request) throws HmsException {

        Long prescriptionId = prescriptionRepository.save(request.toEntity()).getId();

        if (request.getMedicines() != null) {
            request.getMedicines().forEach(medicine -> medicine.setPrescriptionId(prescriptionId));
            medicineService.saveAllMedicine(request.getMedicines());
        }

        return prescriptionId;
    }

    @Override
    public PrescriptionDTO getPrescriptionByAppointmentId(Long appointmentId) throws HmsException {

        PrescriptionDTO prescriptionDTO = prescriptionRepository.findByAppointment_Id(appointmentId)
                .orElseThrow(() -> new HmsException("PRESCRIPTION_NOT_FOUND"))
                .toDTO();

        prescriptionDTO.setMedicines(
                medicineService.getAllMedicineByPrescriptionId(
                        prescriptionDTO.getId()));

        return prescriptionDTO;
    }

    @Override
    public PrescriptionDTO getPrescriptionById(Long prescriptionId) throws HmsException {
    
        PrescriptionDTO dto =
            prescriptionRepository.findById(prescriptionId)
                .orElseThrow(() -> new HmsException("PRESCRIPTION_NOT_FOUND"))
                .toDTO();
    
        dto.setMedicines(
            medicineService.getAllMedicineByPrescriptionId(dto.getId())
        );
    
        return dto;
    }
}
