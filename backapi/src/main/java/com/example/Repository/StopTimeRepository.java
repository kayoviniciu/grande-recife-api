package com.example.Repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Models.StopTime_Model;

public interface StopTimeRepository
        extends JpaRepository<StopTime_Model, Long> {
}