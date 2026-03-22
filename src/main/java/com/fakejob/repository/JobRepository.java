package com.fakejob.repository;

import com.fakejob.model.Job;
import java.util.List;

/**
 * Interface for data management.
 * Demonstrates: Abstraction of the storage layer.
 */
public interface JobRepository {
    void save(Job job);

    List<Job> getAll();

    Job findById(String id);

    void delete(String id);

    void clear();
}
