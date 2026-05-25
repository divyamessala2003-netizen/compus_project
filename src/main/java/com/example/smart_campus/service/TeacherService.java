package com.example.smart_campus.service;

import java.util.List;
import com.example.smart_campus.entity.Teacher;

public interface TeacherService {

    Teacher saveTeacher(Teacher teacher);

    List<Teacher> getAllTeachers();

    Teacher getTeacherById(Integer id);

    Teacher updateTeacher(Integer id, Teacher teacher);

    void deleteTeacher(Integer id);

	Teacher login(String email, String password);
}