package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class EmployeeDashboard extends JFrame {

    private JButton btnLogout, btnProfile, btnActivity;
    private int currentUserId;
    private String currentUserFullName;

    // constructor now accepts userId and fullName
    public EmployeeDashboard(int userId, String fullName) {
        this.currentUserId = userId;
        this.currentUserFullName = (fullName == null ? "" : fullName);

        setTitle("Employee Dashboard - ISecurity Management System");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblWelcome = new JLabel("Welcome, " + (currentUserFullName.isEmpty() ? "Employee" : currentUserFullName) + "!");
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 20));
        lblWelcome.setBounds(120, 40, 400, 30);
        add(lblWelcome);

        btnProfile = new JButton("View Profile");
        btnProfile.setBounds(200, 120, 200, 40);
        add(btnProfile);

        btnActivity = new JButton("My Activity Logs");
        btnActivity.setBounds(200, 180, 200, 40);
        add(btnActivity);

        btnLogout = new JButton("Logout");
        btnLogout.setBounds(200, 240, 200, 40);
        add(btnLogout);

        // Open Employee Profile Window (pass userId and fullName)
        btnProfile.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                EmployeeProfileFrame profileFrame = new EmployeeProfileFrame(currentUserId, currentUserFullName);
                profileFrame.setVisible(true);
            }
        });

        // Open Employee Activity Log Window (pass userId)
        btnActivity.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                EmployeeActivityLogsFrame logFrame = new EmployeeActivityLogsFrame(currentUserId);
                logFrame.setVisible(true);
            }
        });

        // Logout
        btnLogout.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                dispose();
                new LoginForm().setVisible(true);
            }
        });
    }

    // optional main for testing
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                // test with dummy values
                new EmployeeDashboard(1, "Test Employee").setVisible(true);
            }
        });
    }
}
