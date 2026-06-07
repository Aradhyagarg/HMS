package com.hms.appointment.Appointment.dto;

import com.hms.appointment.Appointment.entity.Medicine;
import com.hms.appointment.Appointment.entity.Prescription;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MedicineDTO {
    private Long id;
    private String name;
    private Long medicineId;
    private String dosage;
    private String frequency;
    private Integer duration;
    private String route;
    private String type;
    private String instructions;
    private Long prescriptionId;

    public Medicine toEntity(){
    return new Medicine(id, name, medicineId, dosage, frequency, duration, route, type, instructions, new Prescription(prescriptionId));
    }
}
