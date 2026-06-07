package com.hms.user.userms.dto;


import lombok.Data;
import lombok.NoArgsConstructor;

import com.hms.user.userms.entity.User;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class userDTO {
    private Long id;
    @NotBlank(message = "Name is mandatory")
    private String name;
    @NotBlank(message = "Email is mandatory")
    @Email(message = "Email should be valid")
    private String email;
    @NotBlank(message = "Password is mandatory")
    //@Pattern(regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[\\W_]).{8,15}$", message = "Password must be 8–15 characters long and contain at least 1 uppercase, 1 lowercase, 1 digit, and 1 special character")
    private String password;
    private Roles role;
    private Long profileId;
    private String specialization;

    public User toEntity(){
        return new User(this.id, this.name, this.email, this.password, this.role, this.profileId, this.specialization);
    }
}
