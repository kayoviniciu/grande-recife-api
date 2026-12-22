package com.example.Models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "stop_times")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StopTime_Model {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "trip_id")
    private String tripId;

    @Column(name = "arrival_time")
    private String arrivalTime;

    @Column(name = "departure_time")
    private String departureTime;

    @Column(name = "stop_id")
    private String stopId;

    @Column(name = "stop_sequence")
    private Integer stopSequence;

    @Column(name = "stop_headsign")
    private String stopHeadsign;

    @Column(name = "pickup_type")
    private Integer pickupType;

    @Column(name = "drop_off_type")
    private Integer dropOffType;

    @Column(name = "shape_dist_traveled")
    private Double shapeDistTraveled;
}
