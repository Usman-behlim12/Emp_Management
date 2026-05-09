package com.ui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class EmpManagement extends JFrame {

    JMenuBar bar;
    JMenu menuEmp, menuSalary, menuHelp;
    JMenuItem addEmp, updateEmp, deleteEmp, viewEmp, exitApp;
    JMenuItem salarySlip, updateSalary;

    public EmpManagement() {
        // Set title
        super("Employee Management System");

        // === Create Menu Bar ===
        bar = new JMenuBar();

        // Menus
        menuEmp = new JMenu("Employee");
        menuSalary = new JMenu("Salary");
        menuHelp = new JMenu("Help");

        // Employee Menu Items
        addEmp = new JMenuItem("Add Employee");
        addEmp.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
		new Addemp();		
			}
		});
        updateEmp = new JMenuItem("Update Employee");
        updateEmp.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
		
				new UpdateEmp();
				
			}
		});
        deleteEmp = new JMenuItem("Delete Employee");
        deleteEmp.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				new DeleteEmp();
			}
		});
        viewEmp = new JMenuItem("View Employee");
        viewEmp.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				new ViewEmp();
			}
		});
        exitApp = new JMenuItem("Exit");

        // Salary Menu Items
        salarySlip = new JMenuItem("Generate Salary Slip");
        updateSalary = new JMenuItem("Update Salary");

        // Add menu items to Employee
        menuEmp.add(addEmp);
        menuEmp.add(updateEmp);
        menuEmp.add(deleteEmp);
        menuEmp.add(viewEmp);
        menuEmp.addSeparator(); // neat line
        menuEmp.add(exitApp);

        // Add menu items to Salary
        menuSalary.add(salarySlip);
        menuSalary.add(updateSalary);

        // Add menus to bar
        bar.add(menuEmp);
        bar.add(menuSalary);
        bar.add(menuHelp);

        // Set menubar
        setJMenuBar(bar);

        // === Add a Main Panel ===
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(240, 248, 255)); // light blue shade

        JLabel welcome = new JLabel("Welcome to Employee Management System", JLabel.CENTER);
        welcome.setFont(new Font("Arial", Font.BOLD, 18));
        welcome.setForeground(new Color(25, 25, 112));

        mainPanel.add(welcome, BorderLayout.CENTER);

        add(mainPanel);

        // === Frame Settings ===
        setSize(600, 400);
        setLocationRelativeTo(null); // center on screen
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EmpManagement());
    }
}
