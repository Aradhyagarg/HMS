package com.hms.appointment.Appointment.service;

import java.util.List;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.stereotype.Service;

import com.hms.appointment.Appointment.dto.MedicineDTO;
import com.hms.appointment.Appointment.entity.Medicine;
import com.hms.appointment.Appointment.repository.MedicineRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class MedicineServiceImpl implements MedicineService {
    private final MedicineRepository medicineRepository;

    @Override
    public Long saveMedicine(MedicineDTO request) {
        // TODO Auto-generated method stub
        return medicineRepository.save(request.toEntity()).getId();
    }

    @Override
    public List<MedicineDTO> saveAllMedicine(List<MedicineDTO> requestList) {
        // TODO Auto-generated method stub
        return ((List<Medicine>) medicineRepository.saveAll(requestList.stream().map(MedicineDTO::toEntity).toList())).stream().map(Medicine::toDTO).toList();
        //throw new UnsupportedOperationException("Unimplemented method 'saveAllMedicine'");
    }  

    @Override
    public List<MedicineDTO> getAllMedicineByPrescriptionId(Long prescriptionId) {
        // TODO Auto-generated method stub
        return ((List<Medicine>) medicineRepository.findAllByPrescription_Id(prescriptionId)).stream().map(Medicine::toDTO).toList();
        //throw new UnsupportedOperationException("Unimplemented method 'getAllMedicineByPrescriptionId'");
    }
}
