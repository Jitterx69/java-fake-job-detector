package com.fakejob.engine.strategies;

import com.fakejob.engine.DetectionStrategy;
import com.fakejob.model.Job;

/**
 * Strategy to check for suspicious keywords commonly found in fraudulent job postings.
 * Demonstrates: Implementation of an Interface.
 */
public class KeywordDetectionStrategy implements DetectionStrategy {
    private static final String[] SUSPICIOUS_KEYWORDS = {
        "immediate join", "work from home", "high salary", "no experience",
        "too good to be true", "contact on whatsapp", "pay for training",
        "direct wire transfer", "bank account details", "application fee"
    };

    @Override
    public double evaluate(Job job) {
        String content = (job.getTitle() + " " + job.getDescription() + " " + job.getCompany()).toLowerCase();
        int matches = 0;
        for (String keyword : SUSPICIOUS_KEYWORDS) {
            if (content.contains(keyword)) {
                matches++;
            }
        }

        // Penalty of 0.2 for each occurrence of suspicious keyword, down to 0
        double result = Math.max(0, 1.0 - (0.2 * matches));
        return result;
    }

    @Override
    public String getName() {
        return "Keyword Suspicion Strategy";
    }

    @Override
    public String getSuspicionReason() {
        return "Contains keywords frequently used in phishing scams or fraudulent job postings like 'whatsapp' or 'application fee'.";
    }
}
