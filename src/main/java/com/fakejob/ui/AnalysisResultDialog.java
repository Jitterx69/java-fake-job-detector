package com.fakejob.ui;

import com.fakejob.model.Job;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * Detailed report dialog to show analysis breakdown.
 */
public class AnalysisResultDialog extends JDialog {
    
    public AnalysisResultDialog(JFrame owner, Job job) {
        super(owner, "Full Analysis Report", true);
        setSize(450, 400);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout());

        JPanel root = new JPanel(new BorderLayout(15, 15));
        root.setBorder(new EmptyBorder(25, 25, 25, 25));

        // Header
        JLabel titleLabel = new JLabel("Analysis Report");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(job.isFlagged() ? new Color(255, 107, 107) : new Color(29, 209, 161));
        root.add(titleLabel, BorderLayout.NORTH);

        // Body
        StringBuilder html = new StringBuilder("<html><body style='width: 300px; font-family: sans-serif; font-size: 14pt;'>");
        html.append("<h3>Job: ").append(job.getTitle()).append("</h3>");
        html.append("<p>Company: <b>").append(job.getCompany()).append("</b></p>");
        html.append("<hr/>");
        html.append("<p><b>Trust Score:</b> <span style='font-size: 18pt; color: " + (job.isFlagged() ? "red" : "green") + "'>")
            .append(String.format("%.1f", job.getTrustScore() * 100))
            .append("%</span></p>");
        html.append("<p><b>Status:</b> ").append(job.isFlagged() ? "⚠️ SUSPICIOUS ⚠️" : "✅ VERIFIED/TRUSTED").append("</p>");
        html.append("<p><b>Reason(s) for Score:</b><br/><i>").append(job.getSuspicionReason()).append("</i></p>");
        html.append("</body></html>");

        JLabel contentLabel = new JLabel(html.toString());
        root.add(contentLabel, BorderLayout.CENTER);

        // Footer
        JButton closeBtn = new JButton("Close Report");
        closeBtn.addActionListener(e -> dispose());
        root.add(closeBtn, BorderLayout.SOUTH);

        add(root);
    }
}
