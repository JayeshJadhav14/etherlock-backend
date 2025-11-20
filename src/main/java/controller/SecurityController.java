package com.example.etherlock.controller;

import com.example.etherlock.model.WifiProfile;
import com.example.etherlock.repository.WifiRepository;
import com.example.etherlock.service.VerificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/security")
@CrossOrigin(origins = "*") // Allows Electron App to connect
public class SecurityController {

    @Autowired
    private WifiRepository repository;

    @Autowired
    private VerificationService service;

    // 1. Setup the Safe Zone
    @PostMapping("/create-zone")
    public WifiProfile createZone(@RequestBody WifiProfile profile) {
        return repository.save(profile);
    }

    // 2. Verify Location
    @PostMapping("/verify")
    public String verify(@RequestBody List<String> visibleBssids) {
        boolean isSafe = service.isLocationSafe(visibleBssids);
        return isSafe ? "SAFE" : "UNSAFE";
    }

    // 3. Quick Setup for Browser (Easier than Postman)
    @GetMapping("/quick-setup")
    public WifiProfile quickSetup() {
        WifiProfile profile = new WifiProfile();
        profile.setLocationName("My Office");
        // Use dummy MACs for now. Update later.
        profile.setTrustedBssids(List.of("aa:bb:cc:11:22:33", "11:22:33:44:55:66"));
        return repository.save(profile);
    }
}