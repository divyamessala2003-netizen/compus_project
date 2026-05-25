package com.example.smart_campus.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.security.crypto.bcrypt.
        BCryptPasswordEncoder;

import com.example.smart_campus.entity.Admin;
import com.example.smart_campus.repository.AdminRepo;
import com.example.smart_campus.service.AdminService;

@Service
public class AdminServiceImpl
        implements AdminService {

    @Autowired
    private AdminRepo repo;

    @Autowired
    private BCryptPasswordEncoder encoder;


    @Override
    public Admin saveAdmin(Admin admin) {

        System.out.println(
            "Password received = "
            + admin.getPassword()
        );

        if (admin.getPassword() == null) {

            throw new RuntimeException(
                "Password is NULL from request"
            );
        }

        admin.setPassword(
            encoder.encode(
                admin.getPassword()
            )
        );

        return repo.save(admin);
    }


    @Override
    public List<Admin> getAllAdmins() {

        return repo.findAll();
    }


    @Override
    public Admin getAdminById(Integer id) {

        return repo.findById(id)
            .orElseThrow(() ->
                new RuntimeException(
                    "Admin Not Found"));
    }


    @Override
    public Admin updateAdmin(
            Integer id,
            Admin admin) {

        Admin existing =
            repo.findById(id)
            .orElseThrow(() ->
                new RuntimeException(
                    "Admin Not Found"));

        existing.setName(
            admin.getName());

        existing.setEmail(
            admin.getEmail());

        existing.setPassword(
            encoder.encode(
                admin.getPassword()
            )
        );

        return repo.save(existing);
    }

    @Override
    public Admin login(String email, String password) {

        Admin admin = repo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!encoder.matches(password, admin.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        return admin;
    }
   

    @Override
    public void deleteAdmin(Integer id) {

        repo.deleteById(id);
    }

	@Override
	public Admin saveAdmin1(Admin admin) {
		return null;
	}

}