package com.joysistvi.s20.discussion;

import java.sql.*;

public class Main {

    static String url = "jdbc:mysql://localhost:3306/recording_studio_db";
    static String username = "root";
    static String password = "";

    public static void main(String[] args) {
        viewAllAlbums();
        viewAllSongs();
        viewArchivedAlbums();
        viewArchivedSongs();

        // Examples: replace IDs with values from your own database.
        // searchAlbums("Ben");
        // searchSongs("Harana");
        // archiveAlbum(6);
        // restoreAlbum(6);
        // archiveSong(21);
        // restoreSong(21);
        // createAlbum("Test Album", 2026, 1);
        // updateAlbum(6, "Updated Album", 2026, 1);
        // createSong("Test Song", "Pop", "3:45", 6);
        // updateSong(21, "Updated Song", "Pop", "3:50", 6);
        // deleteSong(21);
        // deleteAlbum(6);
        // viewAlbumById(1);
        // viewSongById(1);
    }

    // Ducking Exception
    static Connection connect() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }

    // [SECTION] ARTISTS CRUD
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
            System.out.println("Read Artists: " + e.getMessage());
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
                viewAllArtists();
            } else {
                System.out.println("\nNo artists was inserted.");
            }

        } catch (SQLException e) {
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
                viewAllArtists();
            } else {
                System.out.println("\nNo artist found with ID " + id + ".");
            }

        } catch (SQLException e) {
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
                viewAllArtists();
            } else {
                System.out.println("\nNo artist found with ID " + id + ".");
            }

        } catch (SQLException e) {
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
                viewAllArtists();
            } else {
                System.out.println("\nNo artist found with ID " + id + ".");
            }

        } catch (SQLException e) {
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
                viewAllArtists();
            } else {
                System.out.println("\nNo artist found with ID " + id + ".");
            }

        } catch (SQLException e) {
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
                "FROM albums " +
                "JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.is_archived = 0";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(query)) {

            System.out.println("\n----- Albums -----");
            System.out.printf("%-4s %-24s %-8s %-20s%n", "ID", "Album Name", "Year", "Artist Name");

            boolean found = false;
            while (res.next()) {
                found = true;
                int id = res.getInt("id");
                String albumName = res.getString("album_name").replaceAll("[\\r\\n]+", " ").trim();
                int year = res.getInt("year");
                String artistName = res.getString("artist_name").replaceAll("[\\r\\n]+", " ").trim();
                System.out.printf("%-4d %-24s %-8d %-20s%n", id, albumName, year, artistName);
            }

            if (!found) {
                System.out.println("No active albums found.");
            }
        } catch (SQLException e) {
            System.out.println("Read Albums Error: " + e.getMessage());
        }
    }

    static void createAlbum(String name, int year, int artistId) {
        String query = "INSERT INTO albums (name, year, artist_id) VALUES (?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, name);
            prep.setInt(2, year);
            prep.setInt(3, artistId);

            int rowsAffected = prep.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("\nAlbum \"" + name + "\" added successfully!");
                viewAllAlbums();
            } else {
                System.out.println("\nNo album was inserted.");
            }
        } catch (SQLException e) {
            System.out.println("Create Album Error: " + e.getMessage());
        }
    }

    static void updateAlbum(int id, String name, int year, int artistId) {
        String query = "UPDATE albums SET name = ?, year = ?, artist_id = ? WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, name);
            prep.setInt(2, year);
            prep.setInt(3, artistId);
            prep.setInt(4, id);

            int rowsAffected = prep.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("\nAlbum ID " + id + " updated successfully!");
                viewAllAlbums();
            } else {
                System.out.println("\nNo album found with ID " + id + ".");
            }
        } catch (SQLException e) {
            System.out.println("Update Album Error: " + e.getMessage());
        }
    }

    static void deleteAlbum(int id) {
        String query = "DELETE FROM albums WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("\nAlbum ID " + id + " deleted successfully!");
                viewAllAlbums();
            } else {
                System.out.println("\nNo album found with ID " + id + ".");
            }
        } catch (SQLException e) {
            System.out.println("Delete Album Error (check if songs still reference this album): " + e.getMessage());
        }
    }

    static void searchAlbums(String keyword) {
        String query = "SELECT albums.id, albums.name AS album_name, albums.year, artists.name AS artist_name " +
                "FROM albums " +
                "JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.name LIKE ? AND albums.is_archived = 0";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, "%" + keyword.trim() + "%");

            try (ResultSet res = prep.executeQuery()) {
                System.out.println("\n----- Album Search Results: \"" + keyword + "\" -----");
                System.out.printf("%-4s %-24s %-8s %-20s%n", "ID", "Album Name", "Year", "Artist Name");

                boolean found = false;
                while (res.next()) {
                    found = true;
                    int id = res.getInt("id");
                    String albumName = res.getString("album_name").replaceAll("[\\r\\n]+", " ").trim();
                    int year = res.getInt("year");
                    String artistName = res.getString("artist_name").replaceAll("[\\r\\n]+", " ").trim();
                    System.out.printf("%-4d %-24s %-8d %-20s%n", id, albumName, year, artistName);
                }

                if (!found) {
                    System.out.println("No active albums matching \"" + keyword + "\".");
                }
            }
        } catch (SQLException e) {
            System.out.println("Search Albums Error: " + e.getMessage());
        }
    }

    static void viewArchivedAlbums() {
        String query = "SELECT albums.id, albums.name AS album_name, albums.year, artists.name AS artist_name " +
                "FROM albums " +
                "JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.is_archived = 1";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(query)) {

            System.out.println("\n----- Archived Albums -----");
            System.out.printf("%-4s %-24s %-8s %-20s%n", "ID", "Album Name", "Year", "Artist Name");

            boolean found = false;
            while (res.next()) {
                found = true;
                int id = res.getInt("id");
                String albumName = res.getString("album_name").replaceAll("[\\r\\n]+", " ").trim();
                int year = res.getInt("year");
                String artistName = res.getString("artist_name").replaceAll("[\\r\\n]+", " ").trim();
                System.out.printf("%-4d %-24s %-8d %-20s%n", id, albumName, year, artistName);
            }

            if (!found) {
                System.out.println("No archived albums found.");
            }
        } catch (SQLException e) {
            System.out.println("Read Archived Albums Error: " + e.getMessage());
        }
    }

    static void archiveAlbum(int id) {
        String query = "UPDATE albums SET is_archived = 1 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);
            int rowsAffected = prep.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("\nAlbum ID " + id + " archived successfully!");
                viewAllAlbums();
            } else {
                System.out.println("\nNo album found with ID " + id + ".");
            }
        } catch (SQLException e) {
            System.out.println("Archive Album Error: " + e.getMessage());
        }
    }

    static void restoreAlbum(int id) {
        String query = "UPDATE albums SET is_archived = 0 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);
            int rowsAffected = prep.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("\nAlbum ID " + id + " restored successfully!");
                viewAllAlbums();
            } else {
                System.out.println("\nNo album found with ID " + id + ".");
            }
        } catch (SQLException e) {
            System.out.println("Restore Album Error: " + e.getMessage());
        }
    }

    static void viewAlbumById(int id) {
        String query = "SELECT albums.id, albums.name AS album_name, albums.year, artists.name AS artist_name, albums.is_archived " +
                "FROM albums " +
                "JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);
            try (ResultSet res = prep.executeQuery()) {
                if (res.next()) {
                    System.out.println("\n----- Album Details -----");
                    System.out.printf("ID: %d | Name: %s | Year: %d | Artist: %s | Archived: %d%n",
                            res.getInt("id"),
                            res.getString("album_name"),
                            res.getInt("year"),
                            res.getString("artist_name"),
                            res.getInt("is_archived"));
                } else {
                    System.out.println("\nNo album found with ID " + id + ".");
                }
            }
        } catch (SQLException e) {
            System.out.println("View Album By ID Error: " + e.getMessage());
        }
    }

    // [SECTION] SONGS CRUD
    static void viewAllSongs() {
        String query = "SELECT songs.id, songs.title, songs.genre, songs.length, " +
                "songs.is_archived, albums.name AS album_name " +
                "FROM songs " +
                "JOIN albums ON songs.album_id = albums.id " +
                "WHERE songs.is_archived = 0";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(query)) {

            System.out.println("\n----- Songs -----");
            System.out.printf("%-4s %-22s %-14s %-8s %-10s %-20s%n",
                    "ID", "Title", "Genre", "Length", "Archived", "Album Name");

            boolean found = false;
            while (res.next()) {
                found = true;
                int id = res.getInt("id");
                String title = res.getString("title").replaceAll("[\\r\\n]+", " ").trim();
                String genre = res.getString("genre").replaceAll("[\\r\\n]+", " ").trim();
                String length = res.getString("length").replaceAll("[\\r\\n]+", " ").trim();
                int isArchived = res.getInt("is_archived");
                String albumName = res.getString("album_name").replaceAll("[\\r\\n]+", " ").trim();
                System.out.printf("%-4d %-22s %-14s %-8s %-10d %-20s%n",
                        id, title, genre, length, isArchived, albumName);
            }

            if (!found) {
                System.out.println("No active songs found.");
            }
        } catch (SQLException e) {
            System.out.println("Read Songs Error: " + e.getMessage());
        }
    }

    static void createSong(String title, String genre, String length, int albumId) {
        String query = "INSERT INTO songs (title, genre, length, album_id) VALUES (?, ?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, title);
            prep.setString(2, genre);
            prep.setString(3, length);
            prep.setInt(4, albumId);

            int rowsAffected = prep.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("\nSong \"" + title + "\" added successfully!");
                viewAllSongs();
            } else {
                System.out.println("\nNo song was inserted.");
            }
        } catch (SQLException e) {
            System.out.println("Create Song Error: " + e.getMessage());
        }
    }

    static void updateSong(int id, String title, String genre, String length, int albumId) {
        String query = "UPDATE songs SET title = ?, genre = ?, length = ?, album_id = ? WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, title);
            prep.setString(2, genre);
            prep.setString(3, length);
            prep.setInt(4, albumId);
            prep.setInt(5, id);

            int rowsAffected = prep.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("\nSong ID " + id + " updated successfully!");
                viewAllSongs();
            } else {
                System.out.println("\nNo song found with ID " + id + ".");
            }
        } catch (SQLException e) {
            System.out.println("Update Song Error: " + e.getMessage());
        }
    }

    static void deleteSong(int id) {
        String query = "DELETE FROM songs WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("\nSong ID " + id + " deleted successfully!");
                viewAllSongs();
            } else {
                System.out.println("\nNo song found with ID " + id + ".");
            }
        } catch (SQLException e) {
            System.out.println("Delete Song Error: " + e.getMessage());
        }
    }

    static void searchSongs(String keyword) {
        String query = "SELECT songs.id, songs.title, songs.genre, songs.length, " +
                "songs.is_archived, albums.name AS album_name " +
                "FROM songs " +
                "JOIN albums ON songs.album_id = albums.id " +
                "WHERE songs.title LIKE ? AND songs.is_archived = 0";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, "%" + keyword.trim() + "%");

            try (ResultSet res = prep.executeQuery()) {
                System.out.println("\n----- Song Search Results: \"" + keyword + "\" -----");
                System.out.printf("%-4s %-22s %-14s %-8s %-10s %-20s%n",
                        "ID", "Title", "Genre", "Length", "Archived", "Album Name");

                boolean found = false;
                while (res.next()) {
                    found = true;
                    int id = res.getInt("id");
                    String title = res.getString("title").replaceAll("[\\r\\n]+", " ").trim();
                    String genre = res.getString("genre").replaceAll("[\\r\\n]+", " ").trim();
                    String length = res.getString("length").replaceAll("[\\r\\n]+", " ").trim();
                    int isArchived = res.getInt("is_archived");
                    String albumName = res.getString("album_name").replaceAll("[\\r\\n]+", " ").trim();
                    System.out.printf("%-4d %-22s %-14s %-8s %-10d %-20s%n",
                            id, title, genre, length, isArchived, albumName);
                }

                if (!found) {
                    System.out.println("No active songs matching \"" + keyword + "\".");
                }
            }
        } catch (SQLException e) {
            System.out.println("Search Songs Error: " + e.getMessage());
        }
    }

    static void viewArchivedSongs() {
        String query = "SELECT songs.id, songs.title, songs.genre, songs.length, " +
                "songs.is_archived, albums.name AS album_name " +
                "FROM songs " +
                "JOIN albums ON songs.album_id = albums.id " +
                "WHERE songs.is_archived = 1";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(query)) {

            System.out.println("\n----- Archived Songs -----");
            System.out.printf("%-4s %-22s %-14s %-8s %-10s %-20s%n",
                    "ID", "Title", "Genre", "Length", "Archived", "Album Name");

            boolean found = false;
            while (res.next()) {
                found = true;
                int id = res.getInt("id");
                String title = res.getString("title").replaceAll("[\\r\\n]+", " ").trim();
                String genre = res.getString("genre").replaceAll("[\\r\\n]+", " ").trim();
                String length = res.getString("length").replaceAll("[\\r\\n]+", " ").trim();
                int isArchived = res.getInt("is_archived");
                String albumName = res.getString("album_name").replaceAll("[\\r\\n]+", " ").trim();
                System.out.printf("%-4d %-22s %-14s %-8s %-10d %-20s%n",
                        id, title, genre, length, isArchived, albumName);
            }

            if (!found) {
                System.out.println("No archived songs found.");
            }
        } catch (SQLException e) {
            System.out.println("Read Archived Songs Error: " + e.getMessage());
        }
    }

    static void archiveSong(int id) {
        String query = "UPDATE songs SET is_archived = 1 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);
            int rowsAffected = prep.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("\nSong ID " + id + " archived successfully!");
                viewAllSongs();
            } else {
                System.out.println("\nNo song found with ID " + id + ".");
            }
        } catch (SQLException e) {
            System.out.println("Archive Song Error: " + e.getMessage());
        }
    }

    static void restoreSong(int id) {
        String query = "UPDATE songs SET is_archived = 0 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);
            int rowsAffected = prep.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("\nSong ID " + id + " restored successfully!");
                viewAllSongs();
            } else {
                System.out.println("\nNo song found with ID " + id + ".");
            }
        } catch (SQLException e) {
            System.out.println("Restore Song Error: " + e.getMessage());
        }
    }

    static void viewSongById(int id) {
        String query = "SELECT songs.id, songs.title, songs.genre, songs.length, " +
                "songs.is_archived, albums.name AS album_name " +
                "FROM songs " +
                "JOIN albums ON songs.album_id = albums.id " +
                "WHERE songs.id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);
            try (ResultSet res = prep.executeQuery()) {
                if (res.next()) {
                    System.out.println("\n----- Song Details -----");
                    System.out.printf("ID: %d | Title: %s | Genre: %s | Length: %s | Album: %s | Archived: %d%n",
                            res.getInt("id"),
                            res.getString("title"),
                            res.getString("genre"),
                            res.getString("length"),
                            res.getString("album_name"),
                            res.getInt("is_archived"));
                } else {
                    System.out.println("\nNo song found with ID " + id + ".");
                }
            }
        } catch (SQLException e) {
            System.out.println("View Song By ID Error: " + e.getMessage());
        }
    }
}