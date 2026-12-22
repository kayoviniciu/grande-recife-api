package com.example.Repository;

import com.example.Models.GtfsCalendar;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GtfsCalendarRepository
        extends JpaRepository<GtfsCalendar, String> {
}