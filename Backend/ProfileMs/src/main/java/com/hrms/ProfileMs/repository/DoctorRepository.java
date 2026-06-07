package com.hrms.ProfileMs.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.hrms.ProfileMs.dto.DoctorDropdown;
import com.hrms.ProfileMs.entity.Doctor;

public interface DoctorRepository extends CrudRepository<Doctor, Long> {
    Optional<Doctor> findByEmail(String email);
    Optional<Doctor> findByLicenseNo(String licenseNo);
    java.util.List<Doctor> findBySpecializationAndIsAvailableTrue(String specialization);
    @Query("SELECT d.id AS id, d.name AS name FROM Doctor d")
    List<DoctorDropdown> findAllDoctorDropdowns();
}
