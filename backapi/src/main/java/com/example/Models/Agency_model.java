package com.example.Models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "agency")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Agency_model {

    @Id
    @Column(name = "agency_id")
    private String agencyId;

    @Column(name = "agency_name")
    private String agencyName;

    @Column(name = "agency_url")
    private String agencyUrl;

    @Column(name = "agency_timezone")
    private String agencyTimezone;

    @Column(name = "agency_lang")
    private String agencyLang;

    @Column(name = "agency_phone")
    private String agencyPhone;

    @Column(name = "agency_email")
    private String agencyEmail;
}
