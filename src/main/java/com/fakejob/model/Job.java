package com.fakejob.model;

import java.util.UUID;

/**
 * Represents a Job Posting entity. 
 * Demonstrates: Encapsulation (Private fields with Getters/Setters)
 */
public class Job {
    private String id;
    private String title;
    private String company;
    private String description;
    private String location;
    private String salary;
    private boolean isFlagged;
    private double trustScore; // 0.0 to 1.0 (Higher is safer)
    private String suspicionReason;

    public Job(String title, String company, String description, String location, String salary) {
        this.id = UUID.randomUUID().toString();
        this.title = title;
        this.company = company;
        this.description = description;
        this.location = location;
        this.salary = salary;
        this.isFlagged = false;
        this.trustScore = 1.0;
        this.suspicionReason = "";
    }

    // Getters and Setters (Encapsulation)
    public String getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getSalary() { return salary; }
    public void setSalary(String salary) { this.salary = salary; }

    public boolean isFlagged() { return isFlagged; }
    public void setFlagged(boolean flagged) { isFlagged = flagged; }

    public double getTrustScore() { return trustScore; }
    public void setTrustScore(double trustScore) { this.trustScore = trustScore; }

    public String getSuspicionReason() { return suspicionReason; }
    public void setSuspicionReason(String suspicionReason) { this.suspicionReason = suspicionReason; }

    @Override
    public String toString() {
        return String.format("[%s] %s at %s (Trust: %.2f%%)", 
                isFlagged ? "SUSPICIOUS" : "OK", title, company, trustScore * 100);
    }
}
