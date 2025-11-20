package com.example.etherlock.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "secure_files")
public class SecureFile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fileName;
    private String fileType;
    private LocalDateTime uploadedAt;
    private String targetUser; // "ALL" or specific username

    @Column(columnDefinition = "bytea")
    private byte[] data;

    // Getters/Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }
    public String getFileType() { return fileType; }
    public void setFileType(String fileType) { this.fileType = fileType; }
    public LocalDateTime getUploadedAt() { return uploadedAt; }
    public void setUploadedAt(LocalDateTime uploadedAt) { this.uploadedAt = uploadedAt; }
    public String getTargetUser() { return targetUser; }
    public void setTargetUser(String targetUser) { this.targetUser = targetUser; }
    public byte[] getData() { return data; }
    public void setData(byte[] data) { this.data = data; }
}