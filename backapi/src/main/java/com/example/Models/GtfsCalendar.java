
package com.example.Models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "service_calendar")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GtfsCalendar {

    @Id
    @Column(name = "service_id")
    private String serviceId;

    private Integer monday;
    private Integer tuesday;
    private Integer wednesday;
    private Integer thursday;
    private Integer friday;
    private Integer saturday;
    private Integer sunday;

    @Column(name = "start_date")
    private String startDate;

    @Column(name = "end_date")
    private String endDate;
}
