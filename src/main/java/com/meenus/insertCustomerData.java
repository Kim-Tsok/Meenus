package com.meenus;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class insertCustomerData {
    public static void main(String[] args) {
        String jdbcUrl = "jdbc:sqlite:meenus.db";
        Scanner input = new Scanner(System.in);

        System.out.print("What is your first name? ");
        String first_name = input.nextLine();
        
        System.out.println("Okay, " + first_name);
        System.out.print("What is your last name? ");
        String last_name = input.nextLine();

        System.out.println("Okay, " + first_name + " " + last_name);
        System.out.print("What is your BVN? ");
        // BVN is 11 digits
        String bvn = input.nextLine();

        try {
            Connection connection = DriverManager.getConnection(jdbcUrl);

            String insertQuery = "INSERT INTO customers (first_name, last_name, bvn) VALUES (?, ?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(insertQuery);
            preparedStatement.setString(1, first_name);
            preparedStatement.setString(2, last_name);
            preparedStatement.setString(3, bvn);
            preparedStatement.executeUpdate();

            preparedStatement.close();
            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
