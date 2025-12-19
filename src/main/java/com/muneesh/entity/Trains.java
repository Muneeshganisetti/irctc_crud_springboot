package com.muneesh.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "trains")
@Data
public class Trains {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "source_station_id", referencedColumnName = "id")
    private Stations sourceStation;
    @JoinColumn(name = "destination_station_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.EAGER)
    private Stations destinationStation;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime departure_time;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime arrival_time;
    private int total_seats;
    private int available_seats;
    private double ticket_fare;
    private int train_id;
}
