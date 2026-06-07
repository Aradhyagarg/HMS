package com.hms.appointment.Appointment.repository;

import org.springframework.data.repository.CrudRepository;

import java.util.Optional;
import com.hms.appointment.Appointment.entity.ApRecord;

public interface ApRecordRepository extends CrudRepository<ApRecord, Long> {
    Optional<ApRecord> findByAppointment_Id(Long appointmentId);
}
