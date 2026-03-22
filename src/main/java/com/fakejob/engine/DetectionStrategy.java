package com.fakejob.engine;

import com.fakejob.model.Job;

/**
 * Interface for all Detection Strategies. 
 * Demonstrates: Abstraction and Polymorphism. 
 * Each strategy can implement a unique rule to identify fraudulent postings.
 */
public interface DetectionStrategy {
    /**
     * Scores a job on a scale of 0.0 (Worst) to 1.0 (Best).
     * @param job Job to analyze
     * @return Score between 0 and 1
     */
    double evaluate(Job job);

    /**
     * @return Human-readable name of the strategy.
     */
    String getName();

    /**
     * @return Reason for a low score.
     */
    String getSuspicionReason();
}
