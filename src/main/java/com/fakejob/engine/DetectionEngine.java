package com.fakejob.engine;

import com.fakejob.model.Job;
import com.fakejob.engine.strategies.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Core engine that aggregates multiple detection strategies.
 * Demonstrates: Composition and Polymorphism.
 */
public class DetectionEngine {
    private List<DetectionStrategy> strategies;

    public DetectionEngine() {
        strategies = new ArrayList<>();
        // Add all built-in strategies - demonstrating Dependency Injection (manual) or Hard-coding for lab simplicity
        strategies.add(new KeywordDetectionStrategy());
        strategies.add(new SalaryAnomalyStrategy());
        strategies.add(new CompanyNameStrategy());
    }

    /**
     * Executes all strategies against a job posting.
     * @param job Job to analyze
     */
    public void analyze(Job job) {
        double totalScore = 0;
        StringBuilder reasons = new StringBuilder();

        for (DetectionStrategy strategy : strategies) {
            double score = strategy.evaluate(job);
            totalScore += score;
            
            // If any strategy flagged it heavily (score < 0.7), add it to reason list
            if (score <= 0.7) {
                if (reasons.length() > 0) reasons.append("; ");
                reasons.append(strategy.getSuspicionReason());
            }
        }

        // Final score (average)
        double averageScore = totalScore / strategies.size();
        job.setTrustScore(averageScore);

        // A job is flagged if its trust score falls below a certain threshold (e.g. 70%)
        if (averageScore <= 0.7) {
            job.setFlagged(true);
            job.setSuspicionReason(reasons.toString());
        } else {
            job.setFlagged(false);
            job.setSuspicionReason("Mostly trustworthy based on current checks.");
        }
    }

    /**
     * Allows adding more strategies at runtime (Polymorphism).
     * @param strategy The new strategy to add.
     */
    public void addStrategy(DetectionStrategy strategy) {
        strategies.add(strategy);
    }
}
