package ui;

import db.DBConnection;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*; // ensure ActionEvent and ActionListener are available
import java.sql.*;

public class SecurityEventPanel extends JPanel {

    private JTable tblEvents;
    private DefaultTableModel model;
    private JButton btnRefresh;
    private JTextField txtSearch;
    private JButton btnSearch;

    public SecurityEventPanel() {
        setLayout(null);

        JLabel lblTitle = new JLabel("Security Events Panel");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitle.setBounds(300, 10, 300, 25);
        add(lblTitle);

        // Search area
        JLabel lblSearch = new JLabel("Search by User ID:");
        lblSearch.setBounds(30, 50, 150, 25);
        add(lblSearch);

        txtSearch = new JTextField();
        txtSearch.setBounds(150, 50, 120, 25);
        add(txtSearch);

        btnSearch = new JButton("Search");
        btnSearch.setBounds(280, 50, 90, 25);
        add(btnSearch);

        btnRefresh = new JButton("Refresh");
        btnRefresh.setBounds(390, 50, 100, 25);
        add(btnRefresh);

        // Table
        model = new DefaultTableModel(new String[]{"EventID", "UserID", "EventType", "Description", "EventTime"}, 0) {
            // make cells non-editable
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblEvents = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(tblEvents);
        scrollPane.setBounds(30, 90, 740, 300);
        add(scrollPane);

        // Load events initially
        loadEvents();

        // Use anonymous inner classes (no lambdas) to avoid 'e' scope issues
        btnRefresh.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                loadEvents();
            }
        });

        btnSearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                String userIdText = txtSearch.getText().trim();
                if (userIdText.isEmpty()) {
                    JOptionPane.showMessageDialog(SecurityEventPanel.this, "Enter a User ID to search (or click Refresh).", "Info", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
                searchEvents(userIdText);
            }
        });
    }

    private void loadEvents() {
        model.setRowCount(0);
        Connection conn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();
            String sql = "SELECT EventID, UserID, EventType, Description, EventTime FROM SecurityEvents ORDER BY EventTime DESC";
            pst = conn.prepareStatement(sql);
            rs = pst.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("EventID"),
                        rs.getInt("UserID"),
                        rs.getString("EventType"),
                        rs.getString("Description"),
                        rs.getTimestamp("EventTime")
                });
            }

            if (model.getRowCount() == 0) {
                // Optional: don't block UI, just inform
                // JOptionPane.showMessageDialog(this, "No security events found.", "Info", JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error loading security events: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException ignored) {}
            try { if (pst != null) pst.close(); } catch (SQLException ignored) {}
            try { if (conn != null) conn.close(); } catch (SQLException ignored) {}
        }
    }

    private void searchEvents(String userId) {
        model.setRowCount(0);
        Connection conn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();
            String sql = "SELECT EventID, UserID, EventType, Description, EventTime FROM SecurityEvents WHERE UserID = ? ORDER BY EventTime DESC";
            pst = conn.prepareStatement(sql);
            pst.setString(1, userId);
            rs = pst.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("EventID"),
                        rs.getInt("UserID"),
                        rs.getString("EventType"),
                        rs.getString("Description"),
                        rs.getTimestamp("EventTime")
                });
            }

            if (model.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "No events found for UserID = " + userId, "Info", JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error searching events: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException ignored) {}
            try { if (pst != null) pst.close(); } catch (SQLException ignored) {}
            try { if (conn != null) conn.close(); } catch (SQLException ignored) {}
        }
    }
}
