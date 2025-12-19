package ui;

import db.DBConnection;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AdminAccessLogsPanel extends JFrame {

    private JTable table;
    private JButton btnRefresh, btnBack;

    public AdminAccessLogsPanel() {
        setTitle("Access Logs - ISecurity Management System");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel lblTitle = new JLabel("System Access Logs", JLabel.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        add(lblTitle, BorderLayout.NORTH);

        String[] columns = {"Log ID", "User ID", "Username", "Action", "Timestamp"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        btnRefresh = new JButton("Refresh");
        btnBack = new JButton("Back");
        bottomPanel.add(btnRefresh);
        bottomPanel.add(btnBack);
        add(bottomPanel, BorderLayout.SOUTH);

        loadLogs();

        btnRefresh.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadLogs();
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

    private void loadLogs() {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);
        Connection conn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();
            String sql = "SELECT a.LogID, a.UserID, u.Username, a.Action, a.Timestamp " +
                         "FROM AccessLogs a LEFT JOIN Users u ON a.UserID = u.UserID " +
                         "ORDER BY a.Timestamp DESC";
            pst = conn.prepareStatement(sql);
            rs = pst.executeQuery();
            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("LogID"),
                        rs.getInt("UserID"),
                        rs.getString("Username"),
                        rs.getString("Action"),
                        rs.getString("Timestamp")
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Failed to load logs: " + e.getMessage());
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException ignored) {}
            try { if (pst != null) pst.close(); } catch (SQLException ignored) {}
            try { if (conn != null) conn.close(); } catch (SQLException ignored) {}
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new AdminAccessLogsPanel().setVisible(true);
            }
        });
    }
}
