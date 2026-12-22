package com.example.Models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "calendar_dates")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CalendarDate_Model {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "service_id")
    private String serviceId;

    @Column(name = "date")
    private String date;

    @Column(name = "exception_type")
    private Integer exceptionType;
}
