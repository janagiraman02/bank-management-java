package com.bank;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankDAO dao = new BankDAO();
        
        System.out.println("======= BANK MANAGEMENT SYSTEM =======");
        System.out.println("1. Register New Customer");
        System.out.println("2. Update Customer Email");
        System.out.print("Choose an option: ");
        int choice = sc.nextInt();
        sc.nextLine(); // Consume the leftover newline


        if (choice == 1) {
            System.out.print("Enter Full Name: ");
            String name = sc.nextLine();
            
            System.out.print("Enter Email Address: ");
            String email = sc.nextLine();
            
            System.out.print("Enter Phone Number: ");
            String phone = sc.nextLine();
            
            // 1. Save the data
            dao.createCustomer(name, email, phone);

            // 2. Immediately show the details back to the user
            dao.showCustomerDetails(email);
        } else if (choice == 2) {
            System.out.print("Enter Customer ID to update: ");
            int id = sc.nextInt();
            sc.nextLine();
            
            System.out.print("Enter New Email: ");
            String newEmail = sc.nextLine();
            
            dao.updateCustomerEmail(id, newEmail);
        }
        
        System.out.println("Program finished.");
        sc.close();
    }
}