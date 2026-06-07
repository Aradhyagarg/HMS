package com.hrms.ProfileMs.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hrms.ProfileMs.dto.DoctorDTO;
import com.hrms.ProfileMs.dto.DoctorDropdown;
import com.hrms.ProfileMs.exception.HmsException;
import com.hrms.ProfileMs.repository.DoctorRepository;

@Service
public class DoctorServiceImpl implements DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;
    
    @Override
    public Long addDoctor(DoctorDTO doctorDTO) throws HmsException {
        if(doctorRepository.findByEmail(doctorDTO.getEmail()).isPresent()) throw new HmsException("DOCTOR_ALREADY_EXISTS");
        if(doctorDTO.getLicenseNo() != null && doctorRepository.findByLicenseNo(doctorDTO.getLicenseNo()).isPresent()) throw new HmsException("DOCTOR_ALREADY_EXISTS");
        return doctorRepository.save(doctorDTO.toEntity()).getId();
    }

    @Override
    public DoctorDTO getDoctorById(Long id) throws HmsException {
        return doctorRepository.findById(id).orElseThrow(() -> new HmsException("DOCTOR_NOT_FOUND")).toDTO();
    }

    @Override
    public DoctorDTO updateDoctor(DoctorDTO doctorDTO) throws HmsException {
        doctorRepository.findById(doctorDTO.getId()).orElseThrow(() -> new HmsException("DOCTOR_NOT_FOUND")).toDTO();
        return doctorRepository.save(doctorDTO.toEntity()).toDTO();
    }

    @Override
    public java.util.List<DoctorDTO> getAllDoctors() throws HmsException {
        java.util.List<com.hrms.ProfileMs.entity.Doctor> doctors = (java.util.List<com.hrms.ProfileMs.entity.Doctor>) doctorRepository.findAll();
        return doctors.stream().map(com.hrms.ProfileMs.entity.Doctor::toDTO).collect(java.util.stream.Collectors.toList());
    }

    @Override
    public Boolean DoctorExists(Long id) throws HmsException {
        // TODO Auto-generated method stub
        return doctorRepository.existsById(id);
        //throw new UnsupportedOperationException("Unimplemented method 'DoctorExists'");
    }

    @Override
    public java.util.List<DoctorDTO> getDoctorsBySpecialization(String specialization) throws HmsException {
        java.util.List<com.hrms.ProfileMs.entity.Doctor> doctors = doctorRepository.findBySpecializationAndIsAvailableTrue(specialization);
        return doctors.stream().map(com.hrms.ProfileMs.entity.Doctor::toDTO).collect(java.util.stream.Collectors.toList());
    }

    @Override
    public DoctorDTO toggleAvailability(Long id, Boolean isAvailable) throws HmsException {
        com.hrms.ProfileMs.entity.Doctor doctor = doctorRepository.findById(id).orElseThrow(() -> new HmsException("DOCTOR_NOT_FOUND"));
        doctor.setIsAvailable(isAvailable);
        return doctorRepository.save(doctor).toDTO();
    }

    @Override
    public List<DoctorDropdown> getDoctorsDropDowns() throws HmsException {
        // TODO Auto-generated method stub
        //throw new UnsupportedOperationException("Unimplemented method 'getDoctorsDropDowns'");
        return doctorRepository.findAllDoctorDropdowns();
    }
}
