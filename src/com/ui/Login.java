package com.ui;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Login extends JFrame {

    JLabel label1, label2, title;
    JTextField field1;
    JPasswordField field2;
    JButton button1, button2;

    public Login() {
        // === Frame Properties ===
        super("User Login");
        setLayout(new BorderLayout());
        setSize(350, 220);
        setLocationRelativeTo(null); // center screen
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // === Title ===
        title = new JLabel("Login", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(new Color(25, 25, 112));
        add(title, BorderLayout.NORTH);

        // === Center Panel for Form ===
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(new Color(245, 245, 245)); // light gray
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        label1 = new JLabel("Username:");
        label1.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(label1, gbc);

        field1 = new JTextField(15);
        gbc.gridx = 1; gbc.gridy = 0;
        formPanel.add(field1, gbc);

        label2 = new JLabel("Password:");
        label2.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(label2, gbc);

        field2 = new JPasswordField(15);
        gbc.gridx = 1; gbc.gridy = 1;
        formPanel.add(field2, gbc);

        // === Buttons ===
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(245, 245, 245));

        button1 = new JButton("Login");
        button1.setBackground(new Color(60, 179, 113));
        button1.setForeground(Color.WHITE);
        button1.setFocusPainted(false);

        button1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = field1.getText();
                String password = new String(field2.getPassword());

                if (username.equals("tom") && password.equals("tom")) {
                    JOptionPane.showMessageDialog(null, "Login Successful!");
                    new EmpManagement();
//                    dispose(); // close login form
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Username or Password", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        button2 = new JButton("Reset");
        button2.setBackground(new Color(220, 20, 60));
        button2.setForeground(Color.WHITE);
        button2.setFocusPainted(false);
        button2.addActionListener(e -> {
            field1.setText("");
            field2.setText("");
        });

        buttonPanel.add(button1);
        buttonPanel.add(button2);

        // Add panels
        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Login());
    }
}
