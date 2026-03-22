package com.fakejob.repository;

import com.fakejob.model.Job;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * In-memory implementation of the JobRepository.
 * Demonstrates: Implementation of an Interface and use of Java Collections (Maps, Lists).
 */
public class InMemoryJobRepository implements JobRepository {
    private Map<String, Job> jobMap;

    public InMemoryJobRepository() {
        this.jobMap = new HashMap<>();
    }

    @Override
    public void save(Job job) {
        jobMap.put(job.getId(), job);
    }

    @Override
    public List<Job> getAll() {
        return new ArrayList<>(jobMap.values());
    }

    @Override
    public Job findById(String id) {
        return jobMap.get(id);
    }

    @Override
    public void delete(String id) {
        jobMap.remove(id);
    }

    @Override
    public void clear() {
        jobMap.clear();
    }
}
