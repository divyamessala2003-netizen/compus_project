package com.example.smart_campus.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.smart_campus.entity.Teacher;
import com.example.smart_campus.service.TeacherService;

@RestController
@RequestMapping("/api")
public class TeacherController {

    @Autowired
    private TeacherService service;

    @PostMapping("/teacher/login")
    public Map<String, String> login(@RequestBody Teacher teacher) {

        Teacher t = service.login(teacher.getEmail(), teacher.getPassword());

        Map<String, String> response = new HashMap<>();
        response.put("name", t.getName());
        response.put("role", t.getRole());

        return response;
    }

    @PostMapping("/teacher/save")
    public Teacher saveTeacher(@RequestBody Teacher teacher) {
        return service.saveTeacher(teacher);
    }

    @GetMapping("/teacher/all")
    public List<Teacher> getAllTeachers() {
        return service.getAllTeachers();
    }

    @GetMapping("/teacher/{id}")
    public Teacher getTeacherById(@PathVariable Integer id) {
        return service.getTeacherById(id);
    }

    @PutMapping("/teacher/update/{id}")
    public Teacher updateTeacher(
            @PathVariable Integer id,
            @RequestBody Teacher teacher) {
        return service.updateTeacher(id, teacher);
    }

    @DeleteMapping("/teacher/{id}")
    public String deleteTeacher(@PathVariable Integer id) {
        service.deleteTeacher(id);
        return "Deleted Successfully";
    }
}