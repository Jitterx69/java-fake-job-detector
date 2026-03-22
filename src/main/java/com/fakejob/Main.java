package com.fakejob;

import com.fakejob.engine.DetectionEngine;
import com.fakejob.model.Job;
import com.fakejob.repository.InMemoryJobRepository;
import com.fakejob.repository.JobRepository;
import com.fakejob.ui.MainFrame;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // 1. Initialize Backend Logic (Engine and Repository)
        DetectionEngine engine = new DetectionEngine();
        JobRepository repository = new InMemoryJobRepository();

        // 2. Pre-load some sample data for demonstration
        loadSeedData(engine, repository);

        // 3. Start Frontend (Swing UI Thread)
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame(engine, repository);
            frame.setVisible(true);
        });
    }

    private static void loadSeedData(DetectionEngine engine, JobRepository repository) {
        // A "Real" Looking Job
        Job realJob = new Job(
            "Software Development Engineer",
            "Google India",
            "Strong command over Java and Data Structures. Experience with cloud platforms preferred.",
            "Bangalore, India",
            "$120,000"
        );
        engine.analyze(realJob);
        repository.save(realJob);

        // A "Fake" Looking Job
        Job fakeJob = new Job(
            "EXCITING WORK AT HOME OPPORTUNITY",
            "International Global Venture Ltd.",
            "Immediate Joiners! No interview required. Direct salary transfer everyday. Contact on Whatsapp +91-9999999999. Pay $100 for background check.",
            "Remote",
            "EARN $500 PER DAY"
        );
        engine.analyze(fakeJob);
        repository.save(fakeJob);
    }
}
