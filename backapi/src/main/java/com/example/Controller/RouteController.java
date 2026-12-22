package com.example.Controller;

import com.example.Models.Route_model;
import com.example.Repository.RouteRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/routes")
public class RouteController extends CrudController<Route_model, String> {

    public RouteController(RouteRepository repository) {
        super(repository);
    }
}