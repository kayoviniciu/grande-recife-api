package com.example.Repository;

import com.example.Models.Route_model;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RouteRepository
        extends JpaRepository<Route_model, String> {
}
