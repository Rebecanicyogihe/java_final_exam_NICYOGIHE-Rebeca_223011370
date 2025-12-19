package ui;

import db.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class RegistrationForm extends JFrame {

    private JTextField txtFullName, txtUsername, txtEmail, txtPhone;
    private JPasswordField txtPassword;
    private JComboBox<String> cmbRole, cmbStatus;
    private JButton btnRegister, btnClear, btnBack;

    public RegistrationForm() {
        setTitle("User Registration - ISecurity");
        setSize(520, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblTitle = new JLabel("Register New User");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setBounds(160, 10, 300, 30);
        add(lblTitle);

        JLabel lblFullName = new JLabel("Full Name:");
        lblFullName.setBounds(50, 60, 120, 25);
        add(lblFullName);

        txtFullName = new JTextField();
        txtFullName.setBounds(170, 60, 280, 25);
        add(txtFullName);

        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setBounds(50, 100, 120, 25);
        add(lblUsername);

        txtUsername = new JTextField();
        txtUsername.setBounds(170, 100, 280, 25);
        add(txtUsername);

        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setBounds(50, 140, 120, 25);
        add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(170, 140, 280, 25);
        add(txtPassword);

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(50, 180, 120, 25);
        add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(170, 180, 280, 25);
        add(txtEmail);

        JLabel lblPhone = new JLabel("Phone:");
        lblPhone.setBounds(50, 220, 120, 25);
        add(lblPhone);

        txtPhone = new JTextField();
        txtPhone.setBounds(170, 220, 280, 25);
        add(txtPhone);

        JLabel lblRole = new JLabel("Role:");
        lblRole.setBounds(50, 260, 120, 25);
        add(lblRole);

        cmbRole = new JComboBox<>();
        cmbRole.setBounds(170, 260, 280, 25);
        add(cmbRole);

        JLabel lblStatus = new JLabel("Status:");
        lblStatus.setBounds(50, 300, 120, 25);
        add(lblStatus);

        cmbStatus = new JComboBox<>(new String[]{"Active", "Inactive"});
        cmbStatus.setBounds(170, 300, 280, 25);
        add(cmbStatus);

        btnRegister = new JButton("Register");
        btnRegister.setBounds(90, 340, 110, 30);
        add(btnRegister);

        btnClear = new JButton("Clear");
        btnClear.setBounds(220, 340, 110, 30);
        add(btnClear);

        btnBack = new JButton("Back");
        btnBack.setBounds(350, 340, 110, 30);
        add(btnBack);

        loadRoles();

        btnRegister.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registerUser();
            }
        });

        btnClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearFields();
            }
        });

        btnBack.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new LoginForm().setVisible(true);
            }
        });
    }

    private void loadRoles() {
        Connection conn = null;
        Statement st = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();
            st = conn.createStatement();
            rs = st.executeQuery("SELECT RoleName FROM Roles");

            cmbRole.removeAllItems();

            while (rs.next()) {
                String role = rs.getString("RoleName");

                // ❌ Exclude Admin role
                if (!role.equalsIgnoreCase("Admin")) {
                    cmbRole.addItem(role);
                }
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Failed to load roles: " + e.getMessage());
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException ignored) {}
            try { if (st != null) st.close(); } catch (SQLException ignored) {}
            try { if (conn != null) conn.close(); } catch (SQLException ignored) {}
        }
    }

    private void registerUser() {
        String fullName = txtFullName.getText().trim();
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());
        String email = txtEmail.getText().trim();
        String phone = txtPhone.getText().trim();
        String roleName = (String) cmbRole.getSelectedItem();
        String status = (String) cmbStatus.getSelectedItem();

        if (username.isEmpty() || password.isEmpty() || roleName == null) {
            JOptionPane.showMessageDialog(this, "Username, password and role are required!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Connection conn = null;
        PreparedStatement pstRole = null;
        PreparedStatement pstInsert = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();

            // get role id
            pstRole = conn.prepareStatement("SELECT RoleID FROM Roles WHERE RoleName = ?");
            pstRole.setString(1, roleName);
            rs = pstRole.executeQuery();

            int roleId = -1;
            if (rs.next()) roleId = rs.getInt("RoleID");
            if (roleId == -1) {
                JOptionPane.showMessageDialog(this, "Invalid role selected", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String sqlInsert = "INSERT INTO Users (FullName, Username, Password, Email, Phone, RoleID, Status) VALUES (?, ?, ?, ?, ?, ?, ?)";
            pstInsert = conn.prepareStatement(sqlInsert);
            pstInsert.setString(1, fullName);
            pstInsert.setString(2, username);
            pstInsert.setString(3, password);
            pstInsert.setString(4, email);
            pstInsert.setString(5, phone);
            pstInsert.setInt(6, roleId);
            pstInsert.setString(7, status);

            int rows = pstInsert.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "User registered successfully!");
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Registration failed", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException ignored) {}
            try { if (pstRole != null) pstRole.close(); } catch (SQLException ignored) {}
            try { if (pstInsert != null) pstInsert.close(); } catch (SQLException ignored) {}
            try { if (conn != null) conn.close(); } catch (SQLException ignored) {}
        }
    }

    private void clearFields() {
        txtFullName.setText("");
        txtUsername.setText("");
        txtPassword.setText("");
        txtEmail.setText("");
        txtPhone.setText("");
        if (cmbRole.getItemCount() > 0) cmbRole.setSelectedIndex(0);
        cmbStatus.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new RegistrationForm().setVisible(true);
            }
        });
    }
}
