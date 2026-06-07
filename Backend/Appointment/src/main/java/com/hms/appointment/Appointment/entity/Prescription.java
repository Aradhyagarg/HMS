package com.hms.appointment.Appointment.entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.hms.appointment.Appointment.dto.PrescriptionDTO;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Prescription {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long patientId;
    private Long doctorId;
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "appointment_id")
    private Appointment appointment;
    private LocalDate prescriptionDate;
    
    @OneToMany(mappedBy = "prescription", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Medicine> medicines = new ArrayList<>();
    private String notes;

    public Prescription(Long id){
        this.id = id;
    }

    public PrescriptionDTO toDTO() { 
        return new PrescriptionDTO(id, patientId, doctorId, appointment.getId(), prescriptionDate, notes, medicines.stream().map(Medicine::toDTO).toList());
    }
}
