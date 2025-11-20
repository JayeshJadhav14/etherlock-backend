package com.example.etherlock.controller;

import com.example.etherlock.model.AdminUser;
import com.example.etherlock.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AdminRepository adminRepository;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody AdminUser user) {
        if (adminRepository.findByUsername(user.getUsername()) != null) {
            return ResponseEntity.badRequest().body("Username exists");
        }
        adminRepository.save(user);
        return ResponseEntity.ok("Success");
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody AdminUser user) {
        AdminUser existing = adminRepository.findByUsername(user.getUsername());
        if (existing == null || !existing.getPassword().equals(user.getPassword())) {
            return ResponseEntity.status(401).body("Invalid Credentials");
        }
        return ResponseEntity.ok("LOGIN_SUCCESS");
    }

    @GetMapping("/users")
    public List<AdminUser> getAllUsers() {
        return adminRepository.findAll();
    }
}