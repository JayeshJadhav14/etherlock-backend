package com.example.etherlock.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class WifiProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String locationName;

    @ElementCollection
    private List<String> trustedBssids;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getLocationName() { return locationName; }
    public void setLocationName(String locationName) { this.locationName = locationName; }
    public List<String> getTrustedBssids() { return trustedBssids; }
    public void setTrustedBssids(List<String> trustedBssids) { this.trustedBssids = trustedBssids; }
}