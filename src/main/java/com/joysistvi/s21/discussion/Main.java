package com.joysistvi.s21.discussion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import org.mindrot.jbcrypt.BCrypt;

public class Main {

    static String url = "jdbc:mysql://localhost:3306/recording_studio_db";
    static String dbUsername = "root";
    static String dbPassword = "";

    public static void main(String[] args) {

        createUser("winter", "winter123", "winter@email.com");
        // Test calls
        // createUser("testuser", "mypassword123", "test@example.com");
        // loginUser("testuser", "mypassword123");
    }

    static Connection connect() throws SQLException {
        return DriverManager.getConnection(url, dbUsername, dbPassword);
    }

    // =========================================================
    // CREATE USER
    // =========================================================

    static void createUser(String username, String rawPassword, String email) {
        String query = "INSERT INTO users (username, password, email) VALUES (?, ?, ?)";

        if (username == null || username.trim().isEmpty()) {
            System.out.println("\nValidation Error: Username is Required");
            return;
        }

        if (email == null || email.trim().isEmpty() || !email.contains("@")) {
            System.out.println("\nValidation Error: Valid email is Required");
            return;
        }

        if (rawPassword == null || rawPassword.trim().length() < 6) {
            System.out.println("\nValidation Error: Password must be at least 6 characters.");
            return;
        }

        String hashedPassword = BCrypt.hashpw(rawPassword.trim(), BCrypt.gensalt());

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, username.trim());
            prep.setString(2, hashedPassword);
            prep.setString(3, email.trim());

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nUser " + username.trim() + " created successfully!");
            }
        } catch (SQLException e) {
            System.out.println("Create User Error: " + e.getMessage());
        }
    }

    // =========================================================
    // LOGIN USER (WITHOUT RETRIEVING ID + BCRYPT VERIFY)
    // =========================================================
    // Teaching Note: Here we only verify credentials and greet the user by username/role—
    // no need to fetch or return the user ID at this stage.

    public static void loginUser(String uname, String candidatePassword) {
        // GUARD CLAUSE 1: Early exit if username is blank/null.
        if (uname == null || uname.trim().isEmpty()) {
            System.out.println("\nValidation Error: Username is required to log in.");
            return;
        }

        // GUARD CLAUSE 2: Early exit if password is missing/empty.
        if (candidatePassword == null || candidatePassword.isEmpty()) {
            System.out.println("\nValidation Error: Password is required to log in.");
            return;
        }

        String query = "SELECT username, password, role FROM users WHERE username = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, uname.trim());

            try (ResultSet rs = prep.executeQuery()) {
                if (rs.next()) {
                    String storedHashedPassword = rs.getString("password");

                    if (BCrypt.checkpw(candidatePassword, storedHashedPassword)) {
                        String role = rs.getString("role");
                        System.out.println("\nLogin successful! Welcome, " + rs.getString("username") + " (" + role + ")");
                    } else {
                        System.out.println("\nLogin failed: Incorrect password.");
                    }
                } else {
                    System.out.println("\nLogin failed: Username not found.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Login Error: " + e.getMessage());
        }
    }
}