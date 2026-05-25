package com.example.smart_campus.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.smart_campus.entity.Resource;

public interface ResourceRepo extends JpaRepository<Resource, Integer> {
}