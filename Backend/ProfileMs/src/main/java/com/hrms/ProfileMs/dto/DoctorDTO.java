package com.hrms.ProfileMs.dto;

import java.time.LocalDate;

import com.hrms.ProfileMs.entity.Doctor;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DoctorDTO {
    private Long id;
    private String name;
    private String email;
    private LocalDate dob;
    private String phone;
    private String address;
    private String licenseNo;
    private String specialization;
    private String department;
    private Integer totalExp;
    private Boolean isAvailable;

    public Doctor toEntity(){
        Boolean available = this.isAvailable != null ? this.isAvailable : true;
        return new Doctor(this.id, this.name, this.email, this.dob, this.phone, this.address, this.licenseNo, this.specialization, this.department, this.totalExp, available);
    }
}
