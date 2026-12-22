package com.example.Controller;

import com.example.Models.GtfsCalendar;
import com.example.Repository.GtfsCalendarRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/calendar")
public class CalendarController
        extends CrudController<GtfsCalendar, String> {

    public CalendarController(GtfsCalendarRepository repository) {
        super(repository);
    }
}