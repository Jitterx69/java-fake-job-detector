package com.fakejob.engine.strategies;

import com.fakejob.engine.DetectionStrategy;
import com.fakejob.model.Job;

/**
 * Strategy to check for suspicious company names or lack thereof.
 * Demonstrates: Encapsulating complex logic inside a Strategy.
 */
public class CompanyNameStrategy implements DetectionStrategy {

    @Override
    public double evaluate(Job job) {
        String companyLower = job.getCompany().toLowerCase();
        
        // No company name or placeholder
        if (companyLower.isEmpty() || companyLower.contains("confidential") || 
            companyLower.contains("undisclosed") || companyLower.contains("secret")) {
            return 0.4;
        }

        // Extremely generic names or suspicious patterns
        if (companyLower.contains("top mnc") || companyLower.contains("fortune 500 company") || 
            companyLower.contains("a big company")) {
            return 0.5;
        }

        // Check for specific fraudulent patterns like "A-1 Recruitment" or "Free Employment Service"
        if (companyLower.contains("recruitment service") || companyLower.contains("consultancy free") || 
            companyLower.contains("direct hiring")) {
            return 0.6;
        }

        return 1.0; // Trustworthy or unknown
    }

    @Override
    public String getName() {
        return "Company Identity Strategy";
    }

    @Override
    public String getSuspicionReason() {
        return "The company name is undisclosed or uses a placeholder that's common in fake postings.";
    }
}
