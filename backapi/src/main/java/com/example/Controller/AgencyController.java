package com.example.Controller;

import com.example.Models.Agency_model;
import com.example.Repository.AgencyRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/agencies")
public class AgencyController extends CrudController<Agency_model, String> {

    public AgencyController(AgencyRepository repository) {
        super(repository);
    }
}