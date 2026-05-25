package com.example.smart_campus.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.smart_campus.entity.Student;
import com.example.smart_campus.service.StudentService;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    @Autowired
    private StudentService service;

    @PostMapping("/save")
    public Student saveStudent(
            @RequestBody Student student) {

        return service.saveStudent(student);
    }

    @GetMapping("/all")
    public List<Student> getAllStudents() {

        return service.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student getStudentById(
            @PathVariable Integer id) {

        return service.getStudentById(id);
    }

    @PutMapping("/update/{id}")
    public Student updateStudent(
            @PathVariable Integer id,
            @RequestBody Student student) {

        return service.updateStudent(id, student);
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(
            @PathVariable Integer id) {

        service.deleteStudent(id);

        return "Student Deleted Successfully";
    }
}