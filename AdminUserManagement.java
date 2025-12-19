package ui;

import db.DBConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AdminUserManagement extends JFrame {

    private JTable tblUsers;
    private DefaultTableModel model;
    private JTextField txtUserID, txtUsername;
    private JPasswordField txtPassword;
    private JComboBox<String> cmbRole, cmbStatus;
    private JButton btnAdd, btnUpdate, btnDelete, btnRefresh, btnBack;

    public AdminUserManagement() {
        setTitle("User Management - ISecurity Management System");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblTitle = new JLabel("User Management Panel");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setBounds(260, 10, 400, 30);
        add(lblTitle);

        model = new DefaultTableModel(new String[]{"UserID", "Username", "Role", "Status"}, 0);
        tblUsers = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(tblUsers);
        scrollPane.setBounds(20, 60, 740, 200);
        add(scrollPane);

        JLabel lblUserID = new JLabel("UserID:");
        lblUserID.setBounds(50, 280, 100, 25);
        add(lblUserID);

        txtUserID = new JTextField();
        txtUserID.setBounds(120, 280, 100, 25);
        txtUserID.setEditable(false);
        add(txtUserID);

        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setBounds(250, 280, 100, 25);
        add(lblUsername);

        txtUsername = new JTextField();
        txtUsername.setBounds(340, 280, 120, 25);
        add(txtUsername);

        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setBounds(480, 280, 100, 25);
        add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(570, 280, 120, 25);
        add(txtPassword);

        JLabel lblRole = new JLabel("Role:");
        lblRole.setBounds(50, 320, 100, 25);
        add(lblRole);

        cmbRole = new JComboBox<>();
        cmbRole.setBounds(120, 320, 120, 25);
        add(cmbRole);

        JLabel lblStatus = new JLabel("Status:");
        lblStatus.setBounds(250, 320, 100, 25);
        add(lblStatus);

        cmbStatus = new JComboBox<>(new String[]{"Active", "Inactive"});
        cmbStatus.setBounds(340, 320, 120, 25);
        add(cmbStatus);

        btnAdd = new JButton("Add");
        btnAdd.setBounds(80, 370, 100, 35);
        add(btnAdd);

        btnUpdate = new JButton("Update");
        btnUpdate.setBounds(200, 370, 100, 35);
        add(btnUpdate);

        btnDelete = new JButton("Delete");
        btnDelete.setBounds(320, 370, 100, 35);
        add(btnDelete);

        btnRefresh = new JButton("Refresh");
        btnRefresh.setBounds(440, 370, 100, 35);
        add(btnRefresh);

        btnBack = new JButton("Back");
        btnBack.setBounds(560, 370, 100, 35);
        add(btnBack);

        loadRoles();
        loadUsers();

        tblUsers.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int i = tblUsers.getSelectedRow();
                if (i >= 0) {
                    txtUserID.setText(model.getValueAt(i, 0).toString());
                    txtUsername.setText(model.getValueAt(i, 1).toString());
                    cmbRole.setSelectedItem(model.getValueAt(i, 2).toString());
                    cmbStatus.setSelectedItem(model.getValueAt(i, 3).toString());
                }
            }
        });

        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addUser();
            }
        });

        btnUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateUser();
            }
        });

        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteUser();
            }
        });

        btnRefresh.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadUsers();
            }
        });

        btnBack.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new AdminDashboard().setVisible(true);
            }
        });
    }

    private void loadRoles() {
        Connection conn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();
            pst = conn.prepareStatement("SELECT RoleName FROM Roles");
            rs = pst.executeQuery();

            cmbRole.removeAllItems();

            while (rs.next()) {
                String role = rs.getString("RoleName");

                // Skip Admin role so it won't appear in combo box
                if (!role.equalsIgnoreCase("Admin")) {
                    cmbRole.addItem(role);
                }
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading roles: " + e.getMessage());
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException ignored) {}
            try { if (pst != null) pst.close(); } catch (SQLException ignored) {}
            try { if (conn != null) conn.close(); } catch (SQLException ignored) {}
        }
    }


    private void loadUsers() {
        Connection conn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        try {
            model.setRowCount(0);
            conn = DBConnection.getConnection();
            String sql = "SELECT u.UserID, u.Username, r.RoleName, u.Status FROM Users u JOIN Roles r ON u.RoleID = r.RoleID";
            pst = conn.prepareStatement(sql);
            rs = pst.executeQuery();
            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("UserID"),
                        rs.getString("Username"),
                        rs.getString("RoleName"),
                        rs.getString("Status")
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading users: " + e.getMessage());
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException ignored) {}
            try { if (pst != null) pst.close(); } catch (SQLException ignored) {}
            try { if (conn != null) conn.close(); } catch (SQLException ignored) {}
        }
    }

    private void addUser() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());
        String roleName = (String) cmbRole.getSelectedItem();
        String status = (String) cmbStatus.getSelectedItem();

        if (username.isEmpty() || password.isEmpty() || roleName == null) {
            JOptionPane.showMessageDialog(this, "Please enter username, password and select role!");
            return;
        }

        Connection conn = null;
        PreparedStatement pstRole = null;
        ResultSet rs = null;
        PreparedStatement pstInsert = null;

        try {
            conn = DBConnection.getConnection();
            pstRole = conn.prepareStatement("SELECT RoleID FROM Roles WHERE RoleName = ?");
            pstRole.setString(1, roleName);
            rs = pstRole.executeQuery();
            int roleId = -1;
            if (rs.next()) roleId = rs.getInt("RoleID");

            pstInsert = conn.prepareStatement("INSERT INTO Users (Username, Password, RoleID, Status) VALUES (?, ?, ?, ?)");
            pstInsert.setString(1, username);
            pstInsert.setString(2, password);
            pstInsert.setInt(3, roleId);
            pstInsert.setString(4, status);
            pstInsert.executeUpdate();

            JOptionPane.showMessageDialog(this, "User added successfully!");
            loadUsers();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error adding user: " + e.getMessage());
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException ignored) {}
            try { if (pstRole != null) pstRole.close(); } catch (SQLException ignored) {}
            try { if (pstInsert != null) pstInsert.close(); } catch (SQLException ignored) {}
            try { if (conn != null) conn.close(); } catch (SQLException ignored) {}
        }
    }

    private void updateUser() {
        String userId = txtUserID.getText().trim();
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());
        String roleName = (String) cmbRole.getSelectedItem();
        String status = (String) cmbStatus.getSelectedItem();

        if (userId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a user from the table!");
            return;
        }

        Connection conn = null;
        PreparedStatement pstRole = null;
        ResultSet rs = null;
        PreparedStatement pstUpdate = null;

        try {
            conn = DBConnection.getConnection();
            pstRole = conn.prepareStatement("SELECT RoleID FROM Roles WHERE RoleName = ?");
            pstRole.setString(1, roleName);
            rs = pstRole.executeQuery();
            int roleId = -1;
            if (rs.next()) roleId = rs.getInt("RoleID");

            pstUpdate = conn.prepareStatement("UPDATE Users SET Username = ?, Password = ?, RoleID = ?, Status = ? WHERE UserID = ?");
            pstUpdate.setString(1, username);
            pstUpdate.setString(2, password);
            pstUpdate.setInt(3, roleId);
            pstUpdate.setString(4, status);
            pstUpdate.setInt(5, Integer.parseInt(userId));
            pstUpdate.executeUpdate();

            JOptionPane.showMessageDialog(this, "User updated successfully!");
            loadUsers();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error updating user: " + e.getMessage());
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException ignored) {}
            try { if (pstRole != null) pstRole.close(); } catch (SQLException ignored) {}
            try { if (pstUpdate != null) pstUpdate.close(); } catch (SQLException ignored) {}
            try { if (conn != null) conn.close(); } catch (SQLException ignored) {}
        }
    }

    private void deleteUser() {
        String userId = txtUserID.getText().trim();
        if (userId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a user to delete!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this user?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        Connection conn = null;
        PreparedStatement pstDelete = null;

        try {
            conn = DBConnection.getConnection();
            pstDelete = conn.prepareStatement("DELETE FROM Users WHERE UserID = ?");
            pstDelete.setInt(1, Integer.parseInt(userId));
            pstDelete.executeUpdate();

            JOptionPane.showMessageDialog(this, "User deleted successfully!");
            loadUsers();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error deleting user: " + e.getMessage());
        } finally {
            try { if (pstDelete != null) pstDelete.close(); } catch (SQLException ignored) {}
            try { if (conn != null) conn.close(); } catch (SQLException ignored) {}
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new AdminUserManagement().setVisible(true);
            }
        });
    }
}
