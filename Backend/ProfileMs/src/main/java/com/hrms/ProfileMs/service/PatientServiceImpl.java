package com.hrms.ProfileMs.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hrms.ProfileMs.dto.PatientDTO;
import com.hrms.ProfileMs.exception.HmsException;
import com.hrms.ProfileMs.repository.PatientRepository;

@Service
public class PatientServiceImpl implements PatientService {

    @Autowired
    private PatientRepository patientRepository;

    @Override
    public Long addPatient(PatientDTO patientDTO) throws HmsException {
        if(patientRepository.findByEmail(patientDTO.getEmail()).isPresent()) throw new HmsException("PATIENT_ALREADY_EXISTS");
        if(patientDTO.getAadharNo() != null && patientRepository.findByAadharNo(patientDTO.getAadharNo()).isPresent()) throw new HmsException("PATIENT_ALREADY_EXISTS");
        return patientRepository.save(patientDTO.toEntity()).getId();
    }

    @Override
    public PatientDTO getPatientById(Long id) throws HmsException {
        return patientRepository.findById(id).orElseThrow(() -> new HmsException("PATIENT_NOT_FOUND")).toDTO();
    }

    @Override
    public PatientDTO updatePatient(PatientDTO patientDTO) throws HmsException {
        patientRepository.findById(patientDTO.getId()).orElseThrow(() -> new HmsException("PATIENT_NOT_FOUND")).toDTO();
        return patientRepository.save(patientDTO.toEntity()).toDTO();
    }

    @Override
    public java.util.List<PatientDTO> getAllPatients() throws HmsException {
        java.util.List<com.hrms.ProfileMs.entity.Patient> patients = (java.util.List<com.hrms.ProfileMs.entity.Patient>) patientRepository.findAll();
        return patients.stream().map(com.hrms.ProfileMs.entity.Patient::toDTO).collect(java.util.stream.Collectors.toList());
    }

    @Override
    public Boolean PatientExists(Long id) throws HmsException {
        // TODO Auto-generated method stub
        return patientRepository.existsById(id);
        //throw new UnsupportedOperationException("Unimplemented method 'PatientExists'");
    }
}
