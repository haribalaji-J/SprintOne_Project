package com.tnsif.admin.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tnsif.admin.entity.Admin;
import com.tnsif.admin.repository.AdminRepository;

@Service
public class AdminService {

    @Autowired
    private AdminRepository repo;

    // Get all Admin records
    public List<Admin> listAll() {
        return repo.findAll();
    }

    // Save a new Admin record
    public void save(Admin a) {
        repo.save(a);
    }

    // Get Admin by ID
    public Admin get(Integer id) {
        Optional<Admin> admin = repo.findById(id);
        return admin.orElse(null); // avoids NoSuchElementException if ID not found
    }

    // Delete Admin by ID
    public void delete(Integer id) {
        repo.deleteById(id);
    }

    // Update Admin (same as save in JPA)
    public void update(Admin a) {
        repo.save(a);
    }
}
