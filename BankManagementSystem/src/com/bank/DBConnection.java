package com.bank;
import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection{
    public static Connection getConnection() {
        Connection conn = null;
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            // Change 'your_password' to your actual Oracle system password
            conn = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "hr", "hr");
        } catch (Exception e) {
            System.out.println("❌ Connection Failed: " + e.getMessage());
        }
        return conn;
    }
}