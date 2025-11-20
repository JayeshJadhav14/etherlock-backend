package com.example.etherlock.repository;

import com.example.etherlock.model.AdminUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdminRepository extends JpaRepository<AdminUser, Long> {
    // Custom query to find a user by their name
    AdminUser findByUsername(String username);
}