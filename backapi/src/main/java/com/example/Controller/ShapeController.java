package com.example.Controller;

import com.example.Models.Shape_Model;
import com.example.Repository.ShapeRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/shapes")
public class ShapeController extends CrudController<Shape_Model, Long> {

    public ShapeController(ShapeRepository repository) {
        super(repository);
    }
}