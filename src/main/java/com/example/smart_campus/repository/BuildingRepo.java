package com.example.smart_campus.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.smart_campus.entity.Building;

public interface BuildingRepo
        extends JpaRepository<Building, Integer> {
}