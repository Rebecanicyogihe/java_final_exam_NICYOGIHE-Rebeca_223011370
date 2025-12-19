package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class OfficerDashboard extends JFrame {

    private JButton btnSecurityEvents, btnAccessLogs, btnLogout;

    public OfficerDashboard() {
        setTitle("Security Officer Dashboard - ISecurity Management System");
        setSize(700, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblWelcome = new JLabel("Welcome, Security Officer!");
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 20));
        lblWelcome.setBounds(200, 40, 400, 30);
        add(lblWelcome);

        btnSecurityEvents = new JButton("View Security Events");
        btnSecurityEvents.setBounds(220, 130, 250, 40);
        add(btnSecurityEvents);

        btnAccessLogs = new JButton("Monitor Access Logs");
        btnAccessLogs.setBounds(220, 190, 250, 40);
        add(btnAccessLogs);

        btnLogout = new JButton("Logout");
        btnLogout.setBounds(220, 250, 250, 40);
        add(btnLogout);

        // open the real panels, not a message box
        btnSecurityEvents.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFrame eventFrame = new JFrame("Security Events");
                eventFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                eventFrame.setSize(850, 500);
                eventFrame.setLayout(new BorderLayout());
                eventFrame.add(new SecurityEventPanel(), BorderLayout.CENTER);
                eventFrame.setLocationRelativeTo(null);
                eventFrame.setVisible(true);
            }
        });

        btnAccessLogs.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFrame logFrame = new JFrame("Access Logs");
                logFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                logFrame.setSize(800, 500);
                logFrame.setLayout(new BorderLayout());
                logFrame.add(new AccessLogsPanel(), BorderLayout.CENTER);
                logFrame.setLocationRelativeTo(null);
                logFrame.setVisible(true);
            }
        });

        btnLogout.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new LoginForm().setVisible(true);
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new OfficerDashboard().setVisible(true);
            }
        });
    }
}
