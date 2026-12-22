package com.example.Repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Models.Agency_model;

public interface AgencyRepository
        extends JpaRepository<Agency_model, String> {
}
