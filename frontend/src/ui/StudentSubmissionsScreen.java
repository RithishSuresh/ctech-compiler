package ui;

import org.json.JSONArray;
import org.json.JSONObject;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

// This is a JDialog, so it appears on top of the dashboard
public class StudentSubmissionsScreen extends JDialog {

    public StudentSubmissionsScreen(Frame owner, JSONArray submissions) {
        super(owner, "My Submissions", true); // True for modal
        setSize(1000, 500);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout(10, 10));

        // --- Title ---
        JLabel titleLabel = new JLabel("My Submission History", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(titleLabel, BorderLayout.NORTH);

        // --- Table of Results ---
        String[] columnNames = {"Snippet", "Language", "Viva Score", "Feedback", "Compiler Output", "Compiler Error"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(tableModel);
        table.setFillsViewportHeight(true);
        table.setRowHeight(25);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.setDefaultEditor(Object.class, null); // Read-only

        // Populate the table
        for (int i = 0; i < submissions.length(); i++) {
            JSONObject sub = submissions.getJSONObject(i);
            Object[] row = new Object[]{
                    sub.optString("snippetTitle", "N/A"),
                    sub.optString("language", "N/A"),
                    sub.optInt("vivaScore", 0),
                    sub.optString("vivaFeedback", "-"),
                    sub.optString("compilerOutput", "-"),
                    sub.optString("compilerError", "-")
            };
            tableModel.addRow(row);
        }

        add(new JScrollPane(table), BorderLayout.CENTER);

        // --- Bottom Panel with Close Button ---
        JPanel southPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        southPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JButton closeBtn = new JButton("Close");
        southPanel.add(closeBtn);
        add(southPanel, BorderLayout.SOUTH);

        // Close this dialog window
        closeBtn.addActionListener(e -> dispose());
    }
}