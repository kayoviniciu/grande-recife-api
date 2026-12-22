package com.example.Controller;

import com.example.Models.StopTime_Model;
import com.example.Repository.StopTimeRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/stop-times")
public class StopTimeController extends CrudController<StopTime_Model, Long> {

    public StopTimeController(StopTimeRepository repository) {
        super(repository);
    }
}
