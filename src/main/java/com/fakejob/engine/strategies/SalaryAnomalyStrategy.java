package com.fakejob.engine.strategies;

import com.fakejob.engine.DetectionStrategy;
import com.fakejob.model.Job;

/**
 * Strategy to check for salary anomalies.
 * If salary is exceptionally high (e.g. > $100,000) for a "Junior" or "No experience required" position,
 * it returns a lower trust score.
 */
public class SalaryAnomalyStrategy implements DetectionStrategy {

    @Override
    public double evaluate(Job job) {
        String salaryLower = job.getSalary().toLowerCase();
        String titleLower = job.getTitle().toLowerCase();

        // Check for common patterns: high salary but "junior" or "no experience" 
        boolean isJunior = titleLower.contains("junior") || titleLower.contains("entry") || 
            job.getDescription().toLowerCase().contains("no experience");

        // Parse salary if possible (simple regex or contains check)
        String salaryValue = salaryLower.replaceAll("[^0-9]", "");
        if (salaryValue.isEmpty()) return 1.0;

        try {
            int salaryNum = Integer.parseInt(salaryValue);
            if (isJunior && salaryNum > 100000) {
                return 0.3; // Very suspicious: Junior role with $100k+ salary in entry level
            }
            if (salaryNum > 250000) {
                return 0.5; // High anomaly in salary
            }
        } catch (NumberFormatException e) {
            // Unparsed salary, skip or penalize if it's very vague (like "Daily $500")
            if (salaryLower.contains("daily") || salaryLower.contains("per day")) {
                return 0.5;
            }
        }

        return 1.0;
    }

    @Override
    public String getName() {
        return "Salary Anomaly Strategy";
    }

    @Override
    public String getSuspicionReason() {
        return "The offered salary is exceptionally high for the requirements or title.";
    }
}
