package com.meenus;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class deleteCustomerData {
    public static void main(String[] args) {
        var url = "jdbc:sqlite:meenus.db";
        var sql = "DELETE FROM customers WHERE id = ?";
        int id;

        Scanner input = new Scanner(System.in);

        System.out.print("What's the customer id? ");
        id =  input.nextInt();

        
        try (var conn = DriverManager.getConnection(url);
             var pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            // execute the delete statement
            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }
}