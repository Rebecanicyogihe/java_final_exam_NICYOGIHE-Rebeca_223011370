package ui;

import db.DBConnection;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class EmployeeActivityLogsFrame extends JFrame {

    private JTable tblLogs;
    private DefaultTableModel model;
    private int userId;

    public EmployeeActivityLogsFrame(int userId) {
        this.userId = userId;

        setTitle("My Activity Logs");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblTitle = new JLabel("Activity Logs");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitle.setBounds(220, 10, 200, 30);
        add(lblTitle);

        model = new DefaultTableModel(new String[]{"LogID", "UserID", "Action", "Timestamp"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblLogs = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(tblLogs);
        scrollPane.setBounds(30, 60, 520, 250);
        add(scrollPane);

        loadActivityLogs();
    }

    private void loadActivityLogs() {
        Connection conn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();
            String sql = "SELECT LogID, UserID, Action, Timestamp FROM AccessLogs WHERE UserID = ? ORDER BY Timestamp DESC";
            pst = conn.prepareStatement(sql);
            pst.setInt(1, userId);
            rs = pst.executeQuery();

            model.setRowCount(0);
            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("LogID"),
                        rs.getInt("UserID"),
                        rs.getString("Action"),
                        rs.getTimestamp("Timestamp")
                });
            }

            if (model.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "No activity logs found for your account.", "Info", JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error loading logs: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException ignored) {}
            try { if (pst != null) pst.close(); } catch (SQLException ignored) {}
            try { if (conn != null) conn.close(); } catch (SQLException ignored) {}
        }
    }
}
