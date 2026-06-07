package com.hrms.ProfileMs.service;

import com.hrms.ProfileMs.dto.PatientDTO;
import com.hrms.ProfileMs.exception.HmsException;

public interface PatientService {
    public Long addPatient(PatientDTO patientDTO) throws HmsException;
    public PatientDTO getPatientById(Long id) throws HmsException;
    public PatientDTO updatePatient(PatientDTO patientDTO) throws HmsException;
    public java.util.List<PatientDTO> getAllPatients() throws HmsException;
    public Boolean PatientExists(Long id) throws HmsException;
}
