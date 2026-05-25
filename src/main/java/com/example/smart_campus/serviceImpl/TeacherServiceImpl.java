package com.example.smart_campus.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.smart_campus.entity.Teacher;
import com.example.smart_campus.exception.ResourceNotFoundException;
import com.example.smart_campus.repository.TeacherRepo;
import com.example.smart_campus.service.TeacherService;

@Service
public class TeacherServiceImpl implements TeacherService {

    @Autowired
    private TeacherRepo repo;

    @Autowired
    private PasswordEncoder encoder;

    @Override
    public Teacher saveTeacher(Teacher teacher) {
        teacher.setPassword(encoder.encode(teacher.getPassword()));
        teacher.setRole("ROLE_TEACHER");
        return repo.save(teacher);
    }

    @Override
    public List<Teacher> getAllTeachers() {
        return repo.findAll();
    }

    @Override
    public Teacher getTeacherById(Integer id) {
        return repo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Teacher not found with id: " + id));
    }

    @Override
    public Teacher updateTeacher(Integer id, Teacher teacher) {

        Teacher existing = repo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Teacher not found with id: " + id));

        existing.setName(teacher.getName());
        existing.setEmail(teacher.getEmail());
        existing.setDepartment(teacher.getDepartment());

        return repo.save(existing);
    }

    @Override
    public void deleteTeacher(Integer id) {
        repo.deleteById(id);
    }

	@Override
	public Teacher login(String email, String password) {
		return null;
	}
}