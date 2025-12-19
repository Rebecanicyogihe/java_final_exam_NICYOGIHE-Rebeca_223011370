package ui;

import db.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class LoginForm extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin, btnExit, btnRegister;

    public LoginForm() {
        setTitle("ISecurity Management System - Login");
        setSize(420, 260);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setBounds(50, 50, 100, 25);
        add(lblUsername);

        txtUsername = new JTextField();
        txtUsername.setBounds(160, 50, 200, 25);
        add(txtUsername);

        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setBounds(50, 90, 100, 25);
        add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(160, 90, 200, 25);
        add(txtPassword);

        btnLogin = new JButton("Login");
        btnLogin.setBounds(70, 150, 90, 30);
        add(btnLogin);

        btnRegister = new JButton("Register");
        btnRegister.setBounds(170, 150, 90, 30);
        add(btnRegister);

        btnExit = new JButton("Exit");
        btnExit.setBounds(270, 150, 90, 30);
        add(btnExit);

        // Login action
        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                loginAction();
            }
        });

        // Register action - opens registration form
        btnRegister.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                dispose();
                RegistrationForm reg = new RegistrationForm();
                reg.setVisible(true);
            }
        });

        // Exit
        btnExit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                System.exit(0);
            }
        });

    }

    private void loginAction() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter username and password", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Connection conn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();
            String sql = "SELECT u.UserID, u.Username, u.Password, u.FullName, r.RoleName " +
                         "FROM Users u LEFT JOIN Roles r ON u.RoleID = r.RoleID " +
                         "WHERE u.Username = ? AND u.Status = 'Active'";
            pst = conn.prepareStatement(sql);
            pst.setString(1, username);
            rs = pst.executeQuery();

            if (rs.next()) {
                String dbPassword = rs.getString("Password");
                String role = rs.getString("RoleName");
                int userId = rs.getInt("UserID");
                String fullName = rs.getString("FullName");

                if (password.equals(dbPassword)) {
                    // record access log
                    recordAccessLog(userId, role + " Login");

                    // update last login
                    updateLastLogin(userId);

                    // open role-based dashboard and pass userId + fullName
                    JOptionPane.showMessageDialog(this, "Login successful. Role: " + role);
                    openDashboard(role, userId, fullName);
                    dispose();
                } else {
                    // record failed attempt
                    int uid = rs.getInt("UserID");
                    recordAccessLog(uid, "Login Failed");
                    JOptionPane.showMessageDialog(this, "Invalid password", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "User not found or inactive", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException ignored) {}
            try { if (pst != null) pst.close(); } catch (SQLException ignored) {}
            try { if (conn != null) conn.close(); } catch (SQLException ignored) {}
        }
    }

    // updated openDashboard signature to accept userId and fullName
    private void openDashboard(String role, int userId, String fullName) {
        if ("Admin".equalsIgnoreCase(role)) {
            AdminDashboard ad = new AdminDashboard();
            ad.setVisible(true);
        } else if ("Security Officer".equalsIgnoreCase(role)) {
            OfficerDashboard od = new OfficerDashboard();
            od.setVisible(true);
        } else if ("Employee".equalsIgnoreCase(role)) {
            // pass current user info to employee dashboard
            EmployeeDashboard ed = new EmployeeDashboard(userId, fullName);
            ed.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Unknown role: " + role, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ===== Update user last login time =====
    private void updateLastLogin(int userId) {
        Connection conn = null;
        PreparedStatement pst = null;
        try {
            conn = DBConnection.getConnection();
            String sql = "UPDATE Users SET LastLogin = NOW() WHERE UserID = ?";
            pst = conn.prepareStatement(sql);
            pst.setInt(1, userId);
            pst.executeUpdate(); // This line performs the UPDATE
        } catch (SQLException e) {
            System.err.println("Failed to update last login: " + e.getMessage());
        } finally {
            try { if (pst != null) pst.close(); } catch (SQLException ignored) {}
            try { if (conn != null) conn.close(); } catch (SQLException ignored) {}
        }
    }

    private void recordAccessLog(int userId, String action) {
        Connection conn = null;
        PreparedStatement pst = null;
        try {
            conn = DBConnection.getConnection();
            String sql = "INSERT INTO AccessLogs (UserID, Action) VALUES (?, ?)";
            pst = conn.prepareStatement(sql);
            pst.setInt(1, userId);
            pst.setString(2, action);
            pst.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Failed to record access log: " + e.getMessage());
        } finally {
            try { if (pst != null) pst.close(); } catch (SQLException ignored) {}
            try { if (conn != null) conn.close(); } catch (SQLException ignored) {}
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new LoginForm().setVisible(true);
            }
        });
    }
}
