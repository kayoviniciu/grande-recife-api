package com.example.Repository;

import com.example.Models.Stop_Model;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StopRepository
        extends JpaRepository<Stop_Model, String> {
}