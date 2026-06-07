package com.hms.user.userms.entity;

import lombok.Data;
import lombok.NoArgsConstructor;

import com.hms.user.userms.dto.Roles;
import com.hms.user.userms.dto.userDTO;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Column(unique = true)
    private String email;
    private String password;
    private Roles role;
    private Long profileId;
    private String specialization;

    public userDTO toDTO(){
        return new userDTO(this.id, this.name, this.email, this.password, this.role, this.profileId, this.specialization);
    }
}
