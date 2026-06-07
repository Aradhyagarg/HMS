package com.hrms.ProfileMs.repository;
import java.util.Optional;

import org.springframework.data.repository.CrudRepository;
import com.hrms.ProfileMs.entity.Patient;

public interface PatientRepository extends CrudRepository<Patient, Long> {
    Optional<Patient> findByEmail(String email);
    Optional<Patient> findByAadharNo(String aadharNo);
}
