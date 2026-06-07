package com.hms.appointment.Appointment.repository;

import org.springframework.data.repository.CrudRepository;
import java.util.List;
import java.util.Optional;
import com.hms.appointment.Appointment.entity.Prescription;

public interface PrescriptionRepository extends CrudRepository<Prescription, Long> {
    Optional<Prescription> findByAppointment_Id(Long appointmentId);
    List<Prescription> findAllByPatientId(Long patientId);
}
