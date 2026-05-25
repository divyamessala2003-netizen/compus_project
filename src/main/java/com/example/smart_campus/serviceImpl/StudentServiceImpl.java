package com.example.smart_campus.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.smart_campus.entity.Student;
import com.example.smart_campus.exception.ResourceNotFoundException;
import com.example.smart_campus.repository.StudentRepo;
import com.example.smart_campus.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepo repo;

    @Autowired
    private PasswordEncoder encoder;

    @Override
    public Student saveStudent(Student student) {

        student.setPassword(encoder.encode(student.getPassword()));
        student.setRole("ROLE_STUDENT");

        
        return repo.save(student);
    }

    @Override
    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    @Override
    public Student getStudentById(Integer id) {
        return repo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student not found with id: " + id));
    }

    @Override
    public Student updateStudent(Integer id, Student student) {

        Student existing = repo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student not found with id: " + id));

        existing.setName(student.getName());
        existing.setEmail(student.getEmail());
        existing.setCourse(student.getCourse());

        return repo.save(existing);
    }

    @Override
    public void deleteStudent(Integer id) {
        repo.deleteById(id);
    }
}