package com.meenus;

import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        var url = "jdbc:sqlite:meenus.db";
        var sql = "SELECT id, first_name, last_name, bvn FROM customers";

        try (var conn = DriverManager.getConnection(url);
             var pstmt = conn.prepareStatement(sql)) {

            var rs = pstmt.executeQuery();

            while (rs.next()) {
                System.out.printf("%-5s%-10s%-15s%-10s%n",
                        rs.getInt("id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("bvn")
                );
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }
}