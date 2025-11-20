package com.example.etherlock.repository; // <--- FIXED PACKAGE

import com.example.etherlock.model.SecureFile; // <--- FIXED IMPORT
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FileRepository extends JpaRepository<SecureFile, Long> {
}