package com.credx.matcher.model;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
public class StudentProfile {
    @Id
    private Long id = 1L;

    private String name = "";
    private String email = "";
    private double gpa;
    private String workAuthorization = "F1";
    private boolean needsVisaSponsorship = true;

    @ElementCollection(fetch = FetchType.EAGER)
    private Set<String> skills = new LinkedHashSet<>();

    @ElementCollection(fetch = FetchType.EAGER)
    private Set<String> preferredRoles = new LinkedHashSet<>();

    @ElementCollection(fetch = FetchType.EAGER)
    private Set<String> preferredLocations = new LinkedHashSet<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public String getWorkAuthorization() {
        return workAuthorization;
    }

    public void setWorkAuthorization(String workAuthorization) {
        this.workAuthorization = workAuthorization;
    }

    public boolean isNeedsVisaSponsorship() {
        return needsVisaSponsorship;
    }

    public void setNeedsVisaSponsorship(boolean needsVisaSponsorship) {
        this.needsVisaSponsorship = needsVisaSponsorship;
    }

    public Set<String> getSkills() {
        return skills;
    }

    public void setSkills(Set<String> skills) {
        this.skills = skills;
    }

    public Set<String> getPreferredRoles() {
        return preferredRoles;
    }

    public void setPreferredRoles(Set<String> preferredRoles) {
        this.preferredRoles = preferredRoles;
    }

    public Set<String> getPreferredLocations() {
        return preferredLocations;
    }

    public void setPreferredLocations(Set<String> preferredLocations) {
        this.preferredLocations = preferredLocations;
    }
}
