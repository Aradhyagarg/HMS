package com.hms.appointment.Appointment.repository;

import org.springframework.data.repository.CrudRepository;
import java.util.List;
import com.hms.appointment.Appointment.entity.Medicine;

public interface MedicineRepository extends CrudRepository<Medicine, Long> {
    List<Medicine> findAllByPrescription_Id(Long prescriptionId);
}
