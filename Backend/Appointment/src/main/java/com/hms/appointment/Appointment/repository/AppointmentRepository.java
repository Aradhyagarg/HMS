package com.hms.appointment.Appointment.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.hms.appointment.Appointment.dto.AppointmentDetails;
import com.hms.appointment.Appointment.entity.Appointment;

@Repository
public interface AppointmentRepository extends CrudRepository<Appointment, Long> {
    List<Appointment> findByPatientId(Long patientId);

    List<Appointment> findByDoctorId(Long doctorId);

    Long countByDoctorIdAndStatus(Long doctorId, com.hms.appointment.Appointment.dto.Status status);

    Long countByDoctorId(Long doctorId);

    Long countByDoctorIdAndAppointmentTime(Long doctorId, java.time.LocalDateTime appointmentTime);

    @Query("SELECT new com.hms.appointment.Appointment.dto.AppointmentDetails(a.id, a.patientId, null, null, null, a.doctorId, null, a.appointmentTime, a.status, a.reason, a.notes) FROM Appointment a WHERE a.patientId = ?1")
    List<AppointmentDetails> findAllbyPatientId(Long patientId);


    @Query("SELECT new com.hms.appointment.Appointment.dto.AppointmentDetails(a.id, a.patientId, null, null, null, a.doctorId, null, a.appointmentTime, a.status, a.reason, a.notes) FROM Appointment a WHERE a.doctorId = ?1")
    List<AppointmentDetails> findAllByDoctorId(Long doctorId);
}
