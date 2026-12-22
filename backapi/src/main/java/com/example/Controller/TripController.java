package com.example.Controller;

import com.example.Models.Trip_Model;
import com.example.Repository.TripRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/trips")
public class TripController extends CrudController<Trip_Model, String> {

    public TripController(TripRepository repository) {
        super(repository);
    }
}