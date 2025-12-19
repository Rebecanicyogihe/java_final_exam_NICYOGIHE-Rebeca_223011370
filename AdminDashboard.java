package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AdminDashboard extends JFrame {

    private JButton btnLogout, btnManageUsers, btnViewLogs;

    public AdminDashboard() {
        setTitle("Admin Dashboard - ISecurity Management System");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblWelcome = new JLabel("Welcome, Admin!");
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 20));
        lblWelcome.setBounds(200, 40, 300, 30);
        add(lblWelcome);

        btnManageUsers = new JButton("Manage Users");
        btnManageUsers.setBounds(200, 100, 200, 40);
        add(btnManageUsers);

        btnViewLogs = new JButton("View Access Logs");
        btnViewLogs.setBounds(200, 160, 200, 40);
        add(btnViewLogs);

        btnLogout = new JButton("Logout");
        btnLogout.setBounds(200, 220, 200, 40);
        add(btnLogout);

        // Manage Users
        btnManageUsers.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                AdminUserManagement mgr = new AdminUserManagement();
                mgr.setVisible(true);
            }
        });

        // View Logs
        btnViewLogs.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                AdminAccessLogsPanel logs = new AdminAccessLogsPanel();
                logs.setVisible(true);
            }
        });

        // Logout
        btnLogout.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                LoginForm login = new LoginForm();
                login.setVisible(true);
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new AdminDashboard().setVisible(true);
            }
        });
    }
}
