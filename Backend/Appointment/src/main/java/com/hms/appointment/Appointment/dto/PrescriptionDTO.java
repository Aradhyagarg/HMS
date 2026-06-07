package com.hms.appointment.Appointment.dto;

import java.time.LocalDate;
import java.util.List;

import com.hms.appointment.Appointment.entity.Appointment;
import com.hms.appointment.Appointment.entity.Prescription;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionDTO {
    private Long id;
    private Long patientId;
    private Long doctorId;
    private Long appointmentId;
    private LocalDate prescriptionDate;
    private String notes;
    private List<MedicineDTO> medicines;

    public Prescription toEntity(){ 
        return new Prescription(id, patientId, doctorId, new Appointment(appointmentId), prescriptionDate, null, notes); 
    }
}
