package com.example.smart_campus.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.smart_campus.entity.Admin;

import java.util.Optional;

public interface AdminRepo extends JpaRepository<Admin, Integer> {

    Optional<Admin> findByEmail(String email);
}