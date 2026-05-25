package com.example.smart_campus.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.smart_campus.entity.Student;

import java.util.Optional;

public interface StudentRepo extends JpaRepository<Student, Integer> {

    Optional<Student> findByEmail(String email);
}