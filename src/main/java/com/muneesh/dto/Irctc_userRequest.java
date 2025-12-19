package com.muneesh.dto;

import com.muneesh.enums.Role;
import jakarta.persistence.Column;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDateTime;



@Data
public class Irctc_userRequest {

    @NotBlank(message = "First name is mandatory")
    private String firstname;
    private String lastname;
    @NotBlank(message = "User_id should be mandatory ")
    @Column(name = "user_id")
    private String userid;
    @Size(min = 6, max = 10, message = "Password must be between 6 and 10 characters")
    @Pattern(regexp = "^(?=.*[A-Z])(?=.*\\d).+$",
            message = "Password must contain one uppercase letter and one digit")
    private String password;
    @NotNull(message = "Role is mandatory")
    private Role role;
    private LocalDateTime createdAt;
}
