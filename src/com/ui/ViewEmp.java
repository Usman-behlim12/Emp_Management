package com.ui;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ViewEmp extends JFrame {

    JTable table;
    DefaultTableModel model;
    JLabel title;

    public ViewEmp() {
        super("View Employees");

        // === Title ===
        title = new JLabel("Employee List", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(new Color(25, 25, 112));

        // === Table ===
        String[] columnNames = {"ID", "Name", "Department", "Email", "Phone", "Salary"};
        model = new DefaultTableModel(columnNames, 0);

        // Add some dummy rows (later you can fetch from DB)
        model.addRow(new Object[]{"101", "Tom", "IT", "tom@example.com", "9876543210", "50000"});
        model.addRow(new Object[]{"102", "Jerry", "HR", "jerry@example.com", "9123456780", "45000"});

        table = new JTable(model);
        table.setFillsViewportHeight(true);
        table.setRowHeight(25);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(173, 216, 230));

        JScrollPane scrollPane = new JScrollPane(table);

        // === Layout ===
        add(title, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // === Frame Settings ===
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ViewEmp());
    }
}
