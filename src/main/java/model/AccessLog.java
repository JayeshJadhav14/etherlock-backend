package com.example.etherlock.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class AccessLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String fileName;
    private String action;
    private LocalDateTime timestamp;

    public AccessLog() {}
    public AccessLog(String username, String fileName, String action) {
        this.username = username;
        this.fileName = fileName;
        this.action = action;
        this.timestamp = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getUsername() { return username; }
    public String getFileName() { return fileName; }
    public String getAction() { return action; }
    public LocalDateTime getTimestamp() { return timestamp; }
}