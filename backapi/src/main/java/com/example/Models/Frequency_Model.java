package com.example.Models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "frequencies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Frequency_Model {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "trip_id")
    private String tripId;

    @Column(name = "start_time")
    private String startTime;

    @Column(name = "end_time")
    private String endTime;

    @Column(name = "headway_secs")
    private Integer headwaySecs;

    @Column(name = "exact_times")
    private Integer exactTimes;
}
