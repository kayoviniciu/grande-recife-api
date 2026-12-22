package com.example.Repository;

import com.example.Models.Trip_Model;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TripRepository
        extends JpaRepository<Trip_Model, String> {
}