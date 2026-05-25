package com.example.smart_campus.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.smart_campus.entity.Teacher;

import java.util.Optional;

public interface TeacherRepo extends JpaRepository<Teacher, Integer> {

    Optional<Teacher> findByEmail(String email);
}