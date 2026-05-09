package com.ui;

import java.awt.*;
import javax.swing.*;

public class UpdateEmp extends JFrame {

    JLabel title, idLabel, nameLabel, deptLabel, emailLabel, phoneLabel, salaryLabel;
    JTextField idField, nameField, deptField, emailField, phoneField, salaryField;
    JButton updateBtn, resetBtn;

    public UpdateEmp() {
        super("Update Employee");

        // === Title ===
        title = new JLabel("Update Employee Details", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(new Color(25, 25, 112));

        // === Form Panel ===
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(new Color(240, 248, 255)); // light blue
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Labels and Fields
        idLabel = new JLabel("Employee ID:");
        nameLabel = new JLabel("Name:");
        deptLabel = new JLabel("Department:");
        emailLabel = new JLabel("Email:");
        phoneLabel = new JLabel("Phone:");
        salaryLabel = new JLabel("Salary:");

        idField = new JTextField(15);
        nameField = new JTextField(15);
        deptField = new JTextField(15);
        emailField = new JTextField(15);
        phoneField = new JTextField(15);
        salaryField = new JTextField(15);

        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(idLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 0;
        formPanel.add(idField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(nameLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 1;
        formPanel.add(nameField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(deptLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 2;
        formPanel.add(deptField, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(emailLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 3;
        formPanel.add(emailField, gbc);

        gbc.gridx = 0; gbc.gridy = 4;
        formPanel.add(phoneLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 4;
        formPanel.add(phoneField, gbc);

        gbc.gridx = 0; gbc.gridy = 5;
        formPanel.add(salaryLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 5;
        formPanel.add(salaryField, gbc);

        // === Buttons ===
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(240, 248, 255));

        updateBtn = new JButton("Update");
        updateBtn.setBackground(new Color(30, 144, 255)); // blue
        updateBtn.setForeground(Color.WHITE);
        updateBtn.setFocusPainted(false);

        resetBtn = new JButton("Reset");
        resetBtn.setBackground(new Color(220, 20, 60)); // red
        resetBtn.setForeground(Color.WHITE);
        resetBtn.setFocusPainted(false);
        resetBtn.addActionListener(e -> {
            idField.setText("");
            nameField.setText("");
            deptField.setText("");
            emailField.setText("");
            phoneField.setText("");
            salaryField.setText("");
        });

        buttonPanel.add(updateBtn);
        buttonPanel.add(resetBtn);

        // === Add to Frame ===
        add(title, BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // === Frame Settings ===
        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new UpdateEmp());
    }
}
