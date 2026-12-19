package com.joysistvi.s20.discussion;

import java.sql.*;

public class Main {

    static String url = "jdbc:mysql://localhost:3306/recording_studio_db";
    static String username = "root";
    static String password = "";

    public static void main(String[] args) {
        // restoreArtist(6);
        searchArtistName("Sku");
        viewAllAlbums();
    }

    // Ducking Exception
    static Connection connect() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }

    static void viewAllArtists() {
        String query = "SELECT * FROM artists WHERE is_archived = 0";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(query)) {

            System.out.println("\n----- Artists -----");
            System.out.printf("%-4s %-20s%n", "ID", "Name");

            while (res.next()) {
                int id = res.getInt("id");
                String name = res.getString("name").replaceAll("[\\r\\n]+", " ").trim();
                System.out.printf("%-4d %-20s%n", id, name);
            }

        } catch (SQLException e) {
            System.out.println("Read Artists :" + e.getMessage());
            e.printStackTrace();
        }
    }

    static void createArtist(String name) {
        String query = "INSERT INTO artists (name) VALUES (?)";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, name);
            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist " + name + " added successfully!\n");
                // RAW (Read After Write)
                viewAllArtists();
            } else {
                System.out.println("\nNo artists was inserted.");
            }

        } catch (Exception e) {
            System.out.println("Create Artist Error: " + e.getMessage());
        }
    }

    static void updateArtist(int id, String name) {
        String query = "UPDATE artists SET name = ? WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, name);
            prep.setInt(2, id);
            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist ID " + id + " updated to " + name + "!\n");
                // RAW (Read After Write)
                viewAllArtists();
            } else {
                System.out.println("\nNo artist found with ID " + id + ".");
            }

        } catch (Exception e) {
            System.out.println("Update Artist Error: " + e.getMessage());
        }
    }

    static void archiveArtist(int id) {
        String query = "UPDATE artists SET is_archived = 1 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);
            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist ID " + id + " archived successfully!\n");
                // RAW (Read After Write)
                viewAllArtists();
            } else {
                System.out.println("\nNo artist found with ID " + id + ".");
            }

        } catch (Exception e) {
            System.out.println("Archive Artist Error: " + e.getMessage());
        }
    }

    static void deleteArtist(int id) {
        String query = "DELETE FROM artists WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);
            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist ID " + id + " deleted successfully!\n");
                // RAW (Read After Write)
                viewAllArtists();
            } else {
                System.out.println("\nNo artist found with ID " + id + ".");
            }

        } catch (Exception e) {
            System.out.println("Delete Artist Error: " + e.getMessage());
        }
    }

    static void restoreArtist(int id) {
        String query = "UPDATE artists SET is_archived = 0 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);
            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist Restored Successfully.");
                // RAW (Read After Write)
                viewAllArtists();
            } else {
                System.out.println("\nNo artist found with ID " + id + ".");
            }

        } catch (Exception e) {
            System.out.println("Restore Artist Error: " + e.getMessage());
        }
    }

    static void searchArtistName(String name) {
        String query = "SELECT * FROM artists WHERE name LIKE ? AND is_archived = 0";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, "%" + name.trim() + "%");

            try (ResultSet res = prep.executeQuery()) {
                System.out.println("\n----- Search Results: \"" + name + "\" -----");
                System.out.printf("%-4s %-20s%n", "ID", "Name");

                boolean found = false;
                while (res.next()) {
                    found = true;
                    int id = res.getInt("id");
                    String artistName = res.getString("name").replaceAll("[\\r\\n]+", " ").trim();
                    System.out.printf("%-4d %-20s%n", id, artistName);
                }

                if (!found) {
                    System.out.println("No active artist matching \"" + name + "\".");
                }
            }

        } catch (SQLException e) {
            System.out.println("Search Artist Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // [SECTION] ALBUMS CRUD
    static void viewAllAlbums() {
        String query = "SELECT albums.id, albums.name AS album_name, albums.year, artists.name AS artist_name " +
                "FROM artists " +
                "JOIN albums " +
                "ON artists.id = albums.artist_id";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(query)) {

            System.out.println("\n----- Albums -----");
            System.out.printf("%-4s %-20s %-10s %-20s%n", "ID", "Album Name", "Year", "Artist Name");

            while (res.next()) {
                int id = res.getInt("id");
                String name = res.getString("album_name");
                int year = res.getInt("year");
                String artistName = res.getString("artist_name");
                System.out.printf("%-4d %-20s %-10d %-20s%n", id, name, year, artistName);
            }
        } catch (SQLException e) {
            System.out.println("Read Albums: " + e.getMessage());
        }
    }

    /*
- DML (Data Manipulation Language): INSERT, UPDATE, DELETE (adds, modifies, or removes data).
            Typically uses PreparedStatement (specially with '?' parameters to prevent SQL injection)
            and executeUpdate(). which returns the number of affected rows (int)
- DQL (Data Query Language): SELECT (reads/fetches data from the database).
            Uses executeQuery, which returns a ResultSet.
            Typically uses Statement when there are no parameters.
            Note: Even for SELECT queries, we still use PreparedStatement whenever there are '?' filters (e.g., WHERE name LIKE ? or WHERE id = ?).
     */
}