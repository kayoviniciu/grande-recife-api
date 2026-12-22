package com.example.Controller;

import com.example.Models.Frequency_Model;
import com.example.Repository.FrequencyRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/frequencies")
public class FrequencyController
        extends CrudController<Frequency_Model, Long> {

    public FrequencyController(FrequencyRepository repository) {
        super(repository);
    }
}