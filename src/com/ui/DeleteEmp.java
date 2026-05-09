package com.ui;

import java.awt.*;
import javax.swing.*;

public class DeleteEmp extends JFrame {

    JLabel title, idLabel;
    JTextField idField;
    JButton deleteBtn, resetBtn;

    public DeleteEmp() {
        super("Delete Employee");

        // === Title ===
        title = new JLabel("Delete Employee", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(new Color(139, 0, 0)); // dark red

        // === Form Panel ===
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(new Color(255, 228, 225)); // light red/pink
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // ID field
        idLabel = new JLabel("Employee ID:");
        idField = new JTextField(15);

        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(idLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 0;
        formPanel.add(idField, gbc);

        // === Buttons ===
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(255, 228, 225));

        deleteBtn = new JButton("Delete");
        deleteBtn.setBackground(new Color(220, 20, 60)); // red
        deleteBtn.setForeground(Color.WHITE);
        deleteBtn.setFocusPainted(false);

        resetBtn = new JButton("Reset");
        resetBtn.setBackground(new Color(105, 105, 105)); // gray
        resetBtn.setForeground(Color.WHITE);
        resetBtn.setFocusPainted(false);
        resetBtn.addActionListener(e -> idField.setText(""));

        buttonPanel.add(deleteBtn);
        buttonPanel.add(resetBtn);

        // === Add to Frame ===
        add(title, BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // === Frame Settings ===
        setSize(350, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DeleteEmp());
    }
}
