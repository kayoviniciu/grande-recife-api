package com.example.Controller;

import com.example.Models.CalendarDate_Model;
import com.example.Repository.CalendarDateRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/calendar-dates")
public class CalendarDateController
        extends CrudController<CalendarDate_Model, Long> {

    public CalendarDateController(CalendarDateRepository repository) {
        super(repository);
    }
}