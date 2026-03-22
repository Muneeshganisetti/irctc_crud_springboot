package com.muneesh.entity;

 import jakarta.persistence.Entity;
 import jakarta.persistence.Id;
 import lombok.Data;
 import jakarta.persistence.Table;


@Entity
@Data
@Table(name = "stations")
public class Stations {
    @Id
    private long id;
    private String name;
    private String code;
    private String city;
    private String state;
}
