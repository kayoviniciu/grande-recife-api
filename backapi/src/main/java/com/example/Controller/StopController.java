package com.example.Controller;

import com.example.Models.Stop_Model;
import com.example.Repository.StopRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/stops")
public class StopController extends CrudController<Stop_Model, String> {

    public StopController(StopRepository repository) {
        super(repository);
    }
}
