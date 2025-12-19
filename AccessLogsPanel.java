package ui;

import db.DBConnection;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class AccessLogsPanel extends JPanel {

    private JTable tblLogs;
    private DefaultTableModel model;

    public AccessLogsPanel() {
        setLayout(null);

        JLabel lblTitle = new JLabel("Access Logs Panel");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitle.setBounds(280, 10, 300, 30);
        add(lblTitle);

        model = new DefaultTableModel(new String[]{"LogID", "UserID", "Action", "Timestamp"}, 0);
        tblLogs = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(tblLogs);
        scrollPane.setBounds(40, 60, 600, 300);
        add(scrollPane);

        loadAccessLogs();
    }

    private void loadAccessLogs() {
        Connection conn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();
            String sql = "SELECT LogID, UserID, Action, Timestamp FROM AccessLogs ORDER BY Timestamp DESC";
            pst = conn.prepareStatement(sql);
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

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error loading access logs: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException ignored) {}
            try { if (pst != null) pst.close(); } catch (SQLException ignored) {}
            try { if (conn != null) conn.close(); } catch (SQLException ignored) {}
        }
    }
}
