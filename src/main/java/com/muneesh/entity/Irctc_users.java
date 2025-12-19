package com.muneesh.entity;

import com.muneesh.enums.Role;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;




@Entity
@NoArgsConstructor //generate a constructor with no arguments(parameterless constructor)
@AllArgsConstructor//generate a constructor with all arguments(parameterized constructor)
@Data
@Table(name = "irctc_users")
public class Irctc_users {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String firstname;
    private String lastname;
    @Column(name = "user_id",unique = true)
    private String userid;
    private String password;
    @Enumerated(EnumType.STRING)
    private Role role;
    @Column(name = "CREATED_AT")
    private LocalDateTime createdAt;


}
