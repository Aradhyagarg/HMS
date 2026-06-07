package com.hrms.ProfileMs.service;

import java.util.List;

import com.hrms.ProfileMs.dto.DoctorDTO;
import com.hrms.ProfileMs.dto.DoctorDropdown;
import com.hrms.ProfileMs.exception.HmsException;

public interface DoctorService {
    public Long addDoctor(DoctorDTO doctorDTO) throws HmsException;
    public DoctorDTO getDoctorById(Long id) throws HmsException;
    public DoctorDTO updateDoctor(DoctorDTO doctorDTO) throws HmsException;
    public java.util.List<DoctorDTO> getAllDoctors() throws HmsException;
    public Boolean DoctorExists(Long id) throws HmsException;
    public java.util.List<DoctorDTO> getDoctorsBySpecialization(String specialization) throws HmsException;
    public DoctorDTO toggleAvailability(Long id, Boolean isAvailable) throws HmsException;
    public List<DoctorDropdown> getDoctorsDropDowns() throws HmsException;
}
