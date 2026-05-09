package com.ui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

import com.operationimp.OperationImp;
import com.pojo.PojoEmp;

public class Addemp extends JFrame {

    JLabel title, id,nameLabel, deptLabel, emailLabel, phoneLabel, salaryLabel;
    JTextField idField,nameField, deptField, emailField, phoneField, salaryField;
    JButton saveBtn, resetBtn;

    public Addemp() {
        super("Add Employee");

        // === Title ===
        title = new JLabel("Add New Employee", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(new Color(25, 25, 112));

        // === Form Panel ===
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(new Color(240, 248, 255)); // light blue
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Labels and Fields
        id = new JLabel("id:");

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
        formPanel.add(id, gbc);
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

        saveBtn = new JButton("Save");
        saveBtn.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				PojoEmp pojoEmp=new PojoEmp();
			    pojoEmp.setId(Integer.parseInt(idField.getText()));
			    pojoEmp.setName(nameField.getText());
			    pojoEmp.setDepart(deptField.getText());
			    pojoEmp.setEmail(emailField.getText());
			    pojoEmp.setPhoneno(phoneField.getText());
			    pojoEmp.setSalary(Integer.parseInt(salaryField.getText()));
			    
			    new OperationImp().addEmp(pojoEmp);
			}
		});
        saveBtn.setBackground(new Color(60, 179, 113));
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFocusPainted(false);

        resetBtn = new JButton("Reset");
        resetBtn.setBackground(new Color(220, 20, 60));
        resetBtn.setForeground(Color.WHITE);
        resetBtn.setFocusPainted(false);
        resetBtn.addActionListener(e -> {
            nameField.setText("");
            deptField.setText("");
            emailField.setText("");
            phoneField.setText("");
            salaryField.setText("");
        });

        buttonPanel.add(saveBtn);
        
        buttonPanel.add(resetBtn);

        // === Add to Frame ===
        add(title, BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // === Frame Settings ===
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Addemp());
    }
}
