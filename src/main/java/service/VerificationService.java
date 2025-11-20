package com.example.etherlock.service;

// FIX: Importing from 'etherlock', NOT 'demo'
import com.example.etherlock.model.WifiProfile;
import com.example.etherlock.repository.WifiRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VerificationService {

    @Autowired
    private WifiRepository repository;

    public boolean isLocationSafe(List<String> currentVisibleBssids) {
        // FIX: Get ALL zones, not just ID 1
        List<WifiProfile> allZones = repository.findAll();

        if (allZones.isEmpty()) return false;

        // Loop through every Safe Zone in the database
        for (WifiProfile zone : allZones) {
            List<String> trusted = zone.getTrustedBssids();
            int matchCount = 0;

            // Check for matches in THIS specific zone
            for (String bssid : currentVisibleBssids) {
                if (trusted.contains(bssid)) {
                    matchCount++;
                }
            }

            // DYNAMIC THRESHOLD LOGIC:
            int requiredMatches = (currentVisibleBssids.size() < 2) ? 1 : 2;

            if (matchCount >= requiredMatches) {
                return true; // We found a matching zone! Stop checking.
            }
        }

        return false; // User didn't match ANY known safe zone
    }
}