package com.example.Repository;

import com.example.Models.Frequency_Model;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FrequencyRepository
        extends JpaRepository<Frequency_Model, Long> {
}