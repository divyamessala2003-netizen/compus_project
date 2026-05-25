package com.example.smart_campus.service;

import java.util.List;

import com.example.smart_campus.entity.Admin;

public interface AdminService {

    Admin saveAdmin(Admin admin);

    List<Admin> getAllAdmins();

    Admin getAdminById(Integer id);

    Admin updateAdmin(
            Integer id,
            Admin admin);

    void deleteAdmin(Integer id);

    Admin login(
            String email,
            String password);

	Admin saveAdmin1(Admin admin);
}