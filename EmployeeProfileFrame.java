package ui;

import db.DBConnection;
import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class EmployeeProfileFrame extends JFrame {

    private JLabel lblNameValue, lblPositionValue;
    private int userId;
    private String userFullName;

    public EmployeeProfileFrame(int userId, String userFullName) {
        this.userId = userId;
        this.userFullName = (userFullName == null ? "" : userFullName);

        setTitle("Employee Profile");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblTitle = new JLabel("Employee Profile");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitle.setBounds(120, 20, 200, 25);
        add(lblTitle);

        JLabel lblName = new JLabel("Full Name:");
        lblName.setBounds(50, 80, 100, 25);
        add(lblName);

        lblNameValue = new JLabel();
        lblNameValue.setBounds(160, 80, 200, 25);
        add(lblNameValue);

        JLabel lblPosition = new JLabel("Position:");
        lblPosition.setBounds(50, 120, 100, 25);
        add(lblPosition);

        lblPositionValue = new JLabel();
        lblPositionValue.setBounds(160, 120, 200, 25);
        add(lblPositionValue);

        loadProfile();
    }

    private void loadProfile() {
        Connection conn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();

            // 1) Try to find a matching Employees record by linking through Users table if Users has employee identifier
            // First try: if Users table has a column FullName, use it to find Employees by FullName (common case)
            if (userFullName != null && !userFullName.trim().isEmpty()) {
                String sqlEmp = "SELECT EmpID, FullName, Position FROM Employees WHERE FullName = ? LIMIT 1";
                pst = conn.prepareStatement(sqlEmp);
                pst.setString(1, userFullName);
                rs = pst.executeQuery();
                if (rs.next()) {
                    lblNameValue.setText(rs.getString("FullName"));
                    lblPositionValue.setText(rs.getString("Position"));
                    return; // found, done
                }
                // close this result & statement before next query
                try { rs.close(); } catch (SQLException ignored) {}
                try { pst.close(); } catch (SQLException ignored) {}
            }

            // 2) Next, try to find employee by matching userId if there is Employees.EmpID == userId (possible mapping)
            String sqlById = "SELECT EmpID, FullName, Position FROM Employees WHERE EmpID = ? LIMIT 1";
            pst = conn.prepareStatement(sqlById);
            pst.setInt(1, userId);
            rs = pst.executeQuery();
            if (rs.next()) {
                lblNameValue.setText(rs.getString("FullName"));
                lblPositionValue.setText(rs.getString("Position"));
                return;
            }
            try { rs.close(); } catch (SQLException ignored) {}
            try { pst.close(); } catch (SQLException ignored) {}

            // 3) Fallback: get full name and role from Users table and show that
            String sqlUser = "SELECT u.FullName, r.RoleName FROM Users u LEFT JOIN Roles r ON u.RoleID = r.RoleID WHERE u.UserID = ? LIMIT 1";
            pst = conn.prepareStatement(sqlUser);
            pst.setInt(1, userId);
            rs = pst.executeQuery();
            if (rs.next()) {
                String full = rs.getString("FullName");
                String role = rs.getString("RoleName");
                lblNameValue.setText(full == null ? "Not Found" : full);
                lblPositionValue.setText(role == null ? "User" : role);
                return;
            }

            // if everything fails
            lblNameValue.setText("Not Found");
            lblPositionValue.setText("Not Found");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error loading profile: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException ignored) {}
            try { if (pst != null) pst.close(); } catch (SQLException ignored) {}
            try { if (conn != null) conn.close(); } catch (SQLException ignored) {}
        }
    }
}
