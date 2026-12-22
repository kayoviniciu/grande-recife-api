package com.example.Repository;

import com.example.Models.CalendarDate_Model;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CalendarDateRepository
        extends JpaRepository<CalendarDate_Model, Long> {
}