package com.credx.matcher.model;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
public class JobListing {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String company;
    private String role;
    private String location;
    private boolean remote;
    private double requiredGpa;
    private String workAuthorization;
    private boolean visaSponsorship;
    private String description;

    @ElementCollection(fetch = FetchType.EAGER)
    private Set<String> requiredSkills = new LinkedHashSet<>();

    public JobListing() {
    }

    public JobListing(String title, String company, String role, String location, boolean remote, double requiredGpa,
                      String workAuthorization, boolean visaSponsorship, String description, Set<String> requiredSkills) {
        this.title = title;
        this.company = company;
        this.role = role;
        this.location = location;
        this.remote = remote;
        this.requiredGpa = requiredGpa;
        this.workAuthorization = workAuthorization;
        this.visaSponsorship = visaSponsorship;
        this.description = description;
        this.requiredSkills = requiredSkills;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public boolean isRemote() {
        return remote;
    }

    public void setRemote(boolean remote) {
        this.remote = remote;
    }

    public double getRequiredGpa() {
        return requiredGpa;
    }

    public void setRequiredGpa(double requiredGpa) {
        this.requiredGpa = requiredGpa;
    }

    public String getWorkAuthorization() {
        return workAuthorization;
    }

    public void setWorkAuthorization(String workAuthorization) {
        this.workAuthorization = workAuthorization;
    }

    public boolean isVisaSponsorship() {
        return visaSponsorship;
    }

    public void setVisaSponsorship(boolean visaSponsorship) {
        this.visaSponsorship = visaSponsorship;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Set<String> getRequiredSkills() {
        return requiredSkills;
    }

    public void setRequiredSkills(Set<String> requiredSkills) {
        this.requiredSkills = requiredSkills;
    }
}
