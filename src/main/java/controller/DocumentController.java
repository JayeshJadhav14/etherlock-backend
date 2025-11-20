package com.example.etherlock.controller;

import com.example.etherlock.model.AccessLog;
import com.example.etherlock.model.SecureFile;
import com.example.etherlock.repository.FileRepository;
import com.example.etherlock.repository.LogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import jakarta.transaction.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/documents")
@CrossOrigin(origins = "*")
public class DocumentController {

    @Autowired
    private FileRepository fileRepository;

    @Autowired
    private LogRepository logRepository;

    // 1. UPLOAD (With Target User)
    @PostMapping("/upload")
    @Transactional
    public ResponseEntity<String> uploadFile(
            @RequestParam("file") MultipartFile file,
            @RequestParam("targetUser") String targetUser) {
        try {
            SecureFile doc = new SecureFile();
            doc.setFileName(file.getOriginalFilename());
            doc.setFileType(file.getContentType());
            doc.setData(file.getBytes());
            doc.setUploadedAt(LocalDateTime.now());
            doc.setTargetUser(targetUser);
            fileRepository.save(doc);
            return ResponseEntity.ok("File Uploaded Successfully");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Upload Failed");
        }
    }

    // 2. LIST FILES (Filtered)
    @GetMapping("/list")
    public List<SecureFile> listFiles(@RequestParam(required = false) String username) {
        List<SecureFile> all = fileRepository.findAll();
        List<SecureFile> filtered = all.stream()
                .filter(f -> "ALL".equals(f.getTargetUser()) || (username != null && username.equals(f.getTargetUser())))
                .toList();
        // Clear data to keep list lightweight
        filtered.forEach(f -> f.setData(null));
        return filtered;
    }

    // 3. DOWNLOAD CONTENT (The Critical Fix: MIME Type + Logging)
    @GetMapping("/content/{id}")
    public ResponseEntity<byte[]> getFileContent(@PathVariable Long id, @RequestParam String username) {
        SecureFile doc = fileRepository.findById(id).orElse(null);
        if (doc == null) return ResponseEntity.notFound().build();

        // A. LOG ACTIVITY (Audit)
        logRepository.save(new AccessLog(username, doc.getFileName(), "OPENED_SECURELY"));

        // B. RETURN FILE WITH CORRECT MIME TYPE (Fixes the "Gibberish" issue)
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(doc.getFileType())) // Tells browser: "This is an image/pdf"
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + doc.getFileName() + "\"")
                .body(doc.getData());
    }

    // 4. GET LOGS
    @GetMapping("/logs")
    public List<AccessLog> getLogs() {
        return logRepository.findAllByOrderByTimestampDesc();
    }
}