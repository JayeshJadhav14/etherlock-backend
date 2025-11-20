package com.example.etherlock.repository;

import com.example.etherlock.model.AccessLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LogRepository extends JpaRepository<AccessLog, Long> {
    List<AccessLog> findAllByOrderByTimestampDesc();
}