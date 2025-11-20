package com.example.etherlock.repository;

import com.example.etherlock.model.WifiProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WifiRepository extends JpaRepository<WifiProfile, Long> {
}