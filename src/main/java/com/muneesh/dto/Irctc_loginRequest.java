package com.muneesh.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;


@Data
public class Irctc_loginRequest {
    @NotBlank(message = "User_id should be mandatory ")
    @Column(name ="user_id")
    private String userid;
    @NotBlank(message = "Password is mandatory")
    private String password;
}
