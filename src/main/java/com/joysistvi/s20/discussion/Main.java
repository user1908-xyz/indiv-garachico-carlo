package com.joysistvi.s20.discussion;

import java.sql.*;

public class Main {

    static String url = "jdbc:mysql://localhost:3306/recording_studio_db";
    static String username = "root";
    static String password = "";

    public static void main(String[] args) {
        viewAllArtists();
    }

    static Connection connect() throws SQLException{
        return DriverManager.getConnection(url, username, password);
    }

    static void viewAllArtists(){
        String query = "SELECT * FROM artists";

        // Try-with resources automatically closes Connection,
//        Statement and ResultSet
        try (Connection conn = connect();
            Statement stmnt = connect().createStatement(); // Create Statement object to send SQL statement
            ResultSet res = stmnt.executeQuery(query) // Execute query and store the returned rows to resultSet

        ) {
            System.out.println("\n-----Artists-----");
            System.out.printf("%-4s %-20s%n", "ID", "Name");

            // res.next() moves the cursor row-by-row; return false when no more rows remain
            while (res.next()) {
                int id = res.getInt("id");
                String name = res.getString("name");

                // Print each row aligned with the header widths above.
                System.out.printf("%-4d %-20s%n", id, name);

            }
        } catch (SQLException e){
            System.out.println("Read Artists: " + e.getMessage());
        }
    }

    static void createArtist(String name){
        String query = "INSERT INTO artist (name) VALUES (?)";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query);
        ) {
            prep.setString(1, name);
            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0 ){
                System.out.println("\nArtist " + name + "added successfully!");

            } else {
                System.out.println("\nNo artists was inserted.");
            }
        } catch (Exception e) {
            System.out.println("Create Artist Error. " + e.getMessage());
        }
    }

    /*
        - DDL (Data Definition Language)

        - DML (Data Manipulation Language): INSERT, UPDATE, DELETE (adds, modifies, or removes data).
            Typically uses PreparedStatement (specially with '?' parameters to prevent SQL injection)
            and executeUpdate(). which returns the number of affected rows (int)

        - DQL (Data Query Language): SELECT (reads/fetches data from the database).
            Uses executeQuery, which returns a ResultSet.
            Typically uses Statement when there are no parameters.

            Note: Even for SELECT queries, we still use PreparedStatement whenever there are '?' filters (e.g., WHERE name LIKE ? or WHERE id = ?).
     */
}