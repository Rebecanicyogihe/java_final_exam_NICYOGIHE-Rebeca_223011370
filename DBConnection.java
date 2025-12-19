package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // Update these according to your MySQL setup
    private static final String URL = "jdbc:mysql://localhost:3306/isecurity?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";       // <-- your MySQL username
    private static final String PASSWORD = "";       // <-- your MySQL password

    public static Connection getConnection() {
        Connection conn = null;

        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Database Connected Successfully!");
        } catch (SQLException e) {
            System.out.println("Database Connection Failed!");
            e.printStackTrace();
        }

        return conn;
    }

    // Optional: test connection
    public static void main(String[] args) {
        Connection conn = DBConnection.getConnection();
        if(conn != null){
            System.out.println("Connection OK!");
        } else {
            System.out.println("Connection FAILED!");
        }
    }
}
