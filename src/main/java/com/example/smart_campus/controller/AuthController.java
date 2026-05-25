package com.example.smart_campus.controller;

import com.example.smart_campus.payload.LoginRequest;
import com.example.smart_campus.payload.LoginResponse;
import com.example.smart_campus.entity.*;
import com.example.smart_campus.repository.*;
import com.example.smart_campus.security.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    @Autowired 
    private AdminRepo adminRepo;

    @Autowired 
    private TeacherRepo teacherRepo;

    @Autowired 
    private StudentRepo studentRepo;

    @Autowired 
    private PasswordEncoder encoder;

    @Autowired 
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public Object login(@RequestBody LoginRequest req) {

        var admin = adminRepo.findByEmail(req.getEmail());
        if (admin.isPresent() &&
            encoder.matches(req.getPassword(), admin.get().getPassword())) {

            String token = jwtUtil.generateToken(
                    admin.get().getEmail(),
                    "ROLE_ADMIN"
            );

            return new LoginResponse(token, "ROLE_ADMIN");
        }

        var teacher = teacherRepo.findByEmail(req.getEmail());
        if (teacher.isPresent() &&
            encoder.matches(req.getPassword(), teacher.get().getPassword())) {

            String token = jwtUtil.generateToken(
                    teacher.get().getEmail(),
                    "ROLE_TEACHER"
            );

            return new LoginResponse(token, "ROLE_TEACHER");
        }

        var student = studentRepo.findByEmail(req.getEmail());
        if (student.isPresent() &&
            encoder.matches(req.getPassword(), student.get().getPassword())) {

            String token = jwtUtil.generateToken(
                    student.get().getEmail(),
                    "ROLE_STUDENT"
            );

            return new LoginResponse(token, "ROLE_STUDENT");
        }

        return "Invalid credentials";
    }

}