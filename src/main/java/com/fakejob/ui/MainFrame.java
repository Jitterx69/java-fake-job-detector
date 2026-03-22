package com.fakejob.ui;

import com.fakejob.engine.DetectionEngine;
import com.fakejob.model.Job;
import com.fakejob.repository.JobRepository;
import com.formdev.flatlaf.FlatDarkLaf;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

/**
 * Main application window for the Fake Job Posting Detection System.
 * Demonstrates: Inheritance (JFrame), Layout Management, and Event Handling.
 */
public class MainFrame extends JFrame {
    private DetectionEngine engine;
    private JobRepository repository;
    private JPanel mainPanel;
    private JTable jobTable;
    private JobTableModel tableModel;

    public MainFrame(DetectionEngine engine, JobRepository repository) {
        this.engine = engine;
        this.repository = repository;

        // Apply Look and Feel
        try {
            UIManager.setLookAndFeel(new FlatDarkLaf());
        } catch (Exception ex) {
            System.err.println("Failed to initialize LaF. Using default.");
        }

        setTitle("Fake Job Detection System - Project Presentation");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);

        initComponents();
    }

    private void initComponents() {
        mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Header Panel (Premium Gradient-like effect)
        JPanel header = createHeader();
        mainPanel.add(header, BorderLayout.NORTH);

        // Sidebar Panel (Form for adding jobs)
        JPanel sidebar = createSidebar();
        mainPanel.add(sidebar, BorderLayout.WEST);

        // Center Panel (Dashboard Table)
        JPanel dashboard = createDashboard();
        mainPanel.add(dashboard, BorderLayout.CENTER);

        add(mainPanel);
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT));
        header.setBackground(new Color(45, 52, 54)); // Darker background
        
        JLabel title = new JLabel("Fake Job Posting Detection System");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        title.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        header.add(title);
        return header;
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(300, 0));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(BorderFactory.createTitledBorder("Add Job Posting for Analysis"));

        // Form Fields
        JTextField titleField = new JTextField();
        JTextField companyField = new JTextField();
        JTextField locationField = new JTextField();
        JTextField salaryField = new JTextField();
        JTextArea descArea = new JTextArea(5, 20);
        descArea.setLineWrap(true);
        JScrollPane scroll = new JScrollPane(descArea);

        sidebar.add(new JLabel("Job Title:"));
        sidebar.add(titleField);
        sidebar.add(Box.createVerticalStrut(10));
        
        sidebar.add(new JLabel("Company:"));
        sidebar.add(companyField);
        sidebar.add(Box.createVerticalStrut(10));

        sidebar.add(new JLabel("Location:"));
        sidebar.add(locationField);
        sidebar.add(Box.createVerticalStrut(10));

        sidebar.add(new JLabel("Salary:"));
        sidebar.add(salaryField);
        sidebar.add(Box.createVerticalStrut(10));

        sidebar.add(new JLabel("Description:"));
        sidebar.add(scroll);
        sidebar.add(Box.createVerticalStrut(20));

        JButton analyzeBtn = new JButton("Run AI Analysis");
        analyzeBtn.setBackground(new Color(9, 132, 227));
        analyzeBtn.setForeground(Color.WHITE);
        analyzeBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        analyzeBtn.addActionListener(e -> {
            String title = titleField.getText();
            String company = companyField.getText();
            String loc = locationField.getText();
            String sal = salaryField.getText();
            String desc = descArea.getText();

            if (title.isEmpty() || company.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Title and Company are required.");
                return;
            }

            Job job = new Job(title, company, desc, loc, sal);
            engine.analyze(job);
            repository.save(job);
            
            updateTable();
            showResult(job);

            // Clear fields
            titleField.setText("");
            companyField.setText("");
            locationField.setText("");
            salaryField.setText("");
            descArea.setText("");
        });

        sidebar.add(analyzeBtn);
        return sidebar;
    }

    private JPanel createDashboard() {
        JPanel dashboard = new JPanel(new BorderLayout());
        dashboard.setBorder(BorderFactory.createTitledBorder("Analysis Results Dashboard"));

        tableModel = new JobTableModel();
        jobTable = new JTable(tableModel);
        jobTable.setRowHeight(30);
        jobTable.getTableHeader().setReorderingAllowed(false);
        
        JScrollPane scrollPane = new JScrollPane(jobTable);
        dashboard.add(scrollPane, BorderLayout.CENTER);

        return dashboard;
    }

    private void updateTable() {
        List<Job> jobs = repository.getAll();
        tableModel.setJobs(jobs);
    }

    private void showResult(Job job) {
        AnalysisResultDialog dialog = new AnalysisResultDialog(this, job);
        dialog.setVisible(true);
    }

    // Helper Inner Class for JTable Data
    class JobTableModel extends javax.swing.table.AbstractTableModel {
        private String[] columns = {"Status", "Job Title", "Company", "Trust Score (%)", "Flagged"};
        private List<Job> jobs = new java.util.ArrayList<>();

        public void setJobs(List<Job> jobs) {
            this.jobs = jobs;
            fireTableDataChanged();
        }

        @Override
        public int getRowCount() { return jobs.size(); }
        @Override
        public int getColumnCount() { return columns.length; }
        @Override
        public String getColumnName(int col) { return columns[col]; }
        @Override
        public Object getValueAt(int row, int col) {
            Job job = jobs.get(row);
            switch (col) {
                case 0: return job.isFlagged() ? "🚩" : "🛡️";
                case 1: return job.getTitle();
                case 2: return job.getCompany();
                case 3: return String.format("%.1f", job.getTrustScore() * 100);
                case 4: return job.isFlagged() ? "Yes" : "No";
                default: return null;
            }
        }
    }
}
