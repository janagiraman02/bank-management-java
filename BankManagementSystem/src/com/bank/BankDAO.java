package com.bank;
import java.sql.*;

public class BankDAO {
    // INSERT: Create a new user with data from Scanner
    public void createCustomer(String name, String email, String phone) {
        // Using customer_seq.NEXTVAL so you don't have to type an ID manually
        String sql = "INSERT INTO customers (customer_id, full_name, email, phone) VALUES (customer_seq.NEXTVAL, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, name);
            pstmt.setString(2, email);
            pstmt.setString(3, phone);
            
            pstmt.executeUpdate();
            System.out.println("---------------------------------");
            System.out.println("✅ Success! Customer '" + name + "' added to Oracle DB.");
            System.out.println("---------------------------------");
            
        } catch (SQLException e) {
            System.out.println("❌ Database Error: " + e.getMessage());
        }
    }

    // UPDATE: Modify data at runtime
    public void updateCustomerEmail(int id, String newEmail) {
        String sql = "UPDATE customers SET email = ? WHERE customer_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, newEmail);
            pstmt.setInt(2, id);
            
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Email updated for ID: " + id);
            } else {
                System.out.println("⚠️ ID not found.");
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void showCustomerDetails(String email) {
        String sql = "SELECT * FROM customers WHERE email = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, email);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                System.out.println("\n--- CUSTOMER ACCOUNT DETAILS ---");
                System.out.println("ID         : " + rs.getInt("customer_id"));
                System.out.println("Full Name  : " + rs.getString("full_name"));
                System.out.println("Email      : " + rs.getString("email"));
                System.out.println("Phone      : " + rs.getString("phone"));
                System.out.println("KYC Status : " + rs.getString("kyc_status"));
                System.out.println("Created At : " + rs.getDate("created_at"));
                System.out.println("--------------------------------\n");
            } else {
                System.out.println("⚠️ No details found for this email.");
            }

        } catch (SQLException e) {
            System.out.println("❌ Error fetching details: " + e.getMessage());
        }
    }
}