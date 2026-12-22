package com.example.Repository;

import com.example.Models.Shape_Model;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShapeRepository
        extends JpaRepository<Shape_Model, Long> {
}