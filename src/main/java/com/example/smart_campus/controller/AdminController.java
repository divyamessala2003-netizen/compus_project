package com.example.smart_campus.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.smart_campus.entity.Admin;
import com.example.smart_campus.service.AdminService;

@RestController

@CrossOrigin(
origins = "http://localhost:5173")

@RequestMapping("/api/admin")

public class AdminController {

    @Autowired
    private AdminService service;

    @PostMapping("/save")
    public Admin saveAdmin(@RequestBody Admin admin) {
        return service.saveAdmin(admin);
    }


    @PostMapping("/login")
    public Admin loginAdmin(
            @RequestBody Admin admin) {

        Admin loggedAdmin =service.login(
                    admin.getEmail(),
                    admin.getPassword());

        if (loggedAdmin == null) {
            throw new RuntimeException(
                "Invalid Email or Password"
            );
        }
        return loggedAdmin;
    }

    @GetMapping("/all")
    public List<Admin> getAllAdmins() {
    	return service.getAllAdmins();
    }
    @GetMapping("/{id}")
    public Admin getAdminById(@PathVariable Integer id) {
        return service.getAdminById(id);
    }
    
    @PutMapping("/update/{id}")
    public Admin updateAdmin(
            @PathVariable Integer id,
            @RequestBody Admin admin) {

        return service.updateAdmin(id, admin);
    }
    
    @DeleteMapping("/delete/{id}")
    public String deleteAdmin(@PathVariable Integer id) {
        service.deleteAdmin(id);
        return "Admin Deleted Successfully";
    }
}