package com.joysistvi.s20.activity;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {

    // Replace with your real MySQL credentials (or copy your existing connect() body)
    private static final String DB_URL = "jdbc:mysql://localhost:3306/recording_studio_db";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "";

    static Connection connect() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    public static void main(String[] args) {
        viewAllAlbums();
        viewAllSongs();
        viewAllArchivedAlbums();
        viewAllArchivedSongs();

        // Uncomment one operation at a time to test, then re-comment.
        // viewAlbumById(1);
        // viewSongById(1);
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
    }

    // =========================================================
    // PART 1: ALBUMS
    // =========================================================

    static void viewAllAlbums() {
        String sql = """
                SELECT albums.id, albums.name, albums.year, artists.name AS artist_name
                FROM albums
                JOIN artists ON albums.artist_id = artists.id
                WHERE albums.is_archived = 0
                ORDER BY albums.id
                """;

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n=== ACTIVE ALBUMS ===");
            boolean hasRows = false;
            System.out.printf("%-5s %-30s %-6s %-25s%n", "ID", "Name", "Year", "Artist");
            System.out.println("-".repeat(70));

            while (rs.next()) {
                hasRows = true;
                System.out.printf("%-5d %-30s %-6d %-25s%n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("year"),
                        rs.getString("artist_name"));
            }

            if (!hasRows) {
                System.out.println("No active albums found.");
            }
        } catch (SQLException e) {
            System.err.println("Error loading albums: " + e.getMessage());
        }
    }

    static void createAlbum(String name, int year, int artistId) {
        String sql = "INSERT INTO albums (name, year, artist_id) VALUES (?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);
            pstmt.setInt(2, year);
            pstmt.setInt(3, artistId);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Album created successfully.");
                viewAllAlbums();
            } else {
                System.out.println("Album was not created.");
            }
        } catch (SQLException e) {
            System.err.println("Error creating album (check if artist_id exists): " + e.getMessage());
        }
    }

    static void updateAlbum(int id, String name, int year, int artistId) {
        String sql = "UPDATE albums SET name = ?, year = ?, artist_id = ? WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);
            pstmt.setInt(2, year);
            pstmt.setInt(3, artistId);
            pstmt.setInt(4, id);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Album updated successfully.");
                viewAllAlbums();
            } else {
                System.out.println("Album ID " + id + " was not found.");
            }
        } catch (SQLException e) {
            System.err.println("Error updating album: " + e.getMessage());
        }
    }

    static void deleteAlbum(int id) {
        String sql = "DELETE FROM albums WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Album deleted successfully.");
                viewAllAlbums();
            } else {
                System.out.println("Album ID " + id + " was not found.");
            }
        } catch (SQLException e) {
            System.err.println("Error deleting album (songs may still reference album ID " + id + "): " + e.getMessage());
        }
    }

    static void searchAlbums(String keyword) {
        String sql = """
                SELECT albums.id, albums.name, albums.year, artists.name AS artist_name
                FROM albums
                JOIN artists ON albums.artist_id = artists.id
                WHERE albums.name LIKE ? AND albums.is_archived = 0
                ORDER BY albums.id
                """;

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "%" + keyword + "%");

            try (ResultSet rs = pstmt.executeQuery()) {
                System.out.println("\n=== ALBUM SEARCH: \"" + keyword + "\" ===");
                boolean hasRows = false;
                System.out.printf("%-5s %-30s %-6s %-25s%n", "ID", "Name", "Year", "Artist");
                System.out.println("-".repeat(70));

                while (rs.next()) {
                    hasRows = true;
                    System.out.printf("%-5d %-30s %-6d %-25s%n",
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getInt("year"),
                            rs.getString("artist_name"));
                }

                if (!hasRows) {
                    System.out.println("No active albums matched \"" + keyword + "\".");
                }
            }
        } catch (SQLException e) {
            System.err.println("Error searching albums: " + e.getMessage());
        }
    }

    static void viewAllArchivedAlbums() {
        String sql = """
                SELECT albums.id, albums.name, albums.year, artists.name AS artist_name
                FROM albums
                JOIN artists ON albums.artist_id = artists.id
                WHERE albums.is_archived = 1
                ORDER BY albums.id
                """;

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n=== ARCHIVED ALBUMS ===");
            boolean hasRows = false;
            System.out.printf("%-5s %-30s %-6s %-25s%n", "ID", "Name", "Year", "Artist");
            System.out.println("-".repeat(70));

            while (rs.next()) {
                hasRows = true;
                System.out.printf("%-5d %-30s %-6d %-25s%n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("year"),
                        rs.getString("artist_name"));
            }

            if (!hasRows) {
                System.out.println("No archived albums found.");
            }
        } catch (SQLException e) {
            System.err.println("Error loading archived albums: " + e.getMessage());
        }
    }

    static void viewArchivedAlbums() {
        viewAllArchivedAlbums();
    }

    static void archiveAlbum(int id) {
        String sql = "UPDATE albums SET is_archived = 1 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Album ID " + id + " archived.");
                viewAllAlbums();
            } else {
                System.out.println("Album ID " + id + " was not found.");
            }
        } catch (SQLException e) {
            System.err.println("Error archiving album: " + e.getMessage());
        }
    }

    static void restoreAlbum(int id) {
        String sql = "UPDATE albums SET is_archived = 0 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Album ID " + id + " restored.");
                viewAllAlbums();
            } else {
                System.out.println("Album ID " + id + " was not found.");
            }
        } catch (SQLException e) {
            System.err.println("Error restoring album: " + e.getMessage());
        }
    }

    // =========================================================
    // PART 2: SONGS
    // =========================================================

    static void viewAllSongs() {
        String sql = """
                SELECT songs.id, songs.title, songs.genre, songs.length,
                       songs.is_archived, albums.name AS album_name
                FROM songs
                JOIN albums ON songs.album_id = albums.id
                WHERE songs.is_archived = 0
                ORDER BY songs.id
                """;

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n=== ACTIVE SONGS ===");
            boolean hasRows = false;
            System.out.printf("%-5s %-28s %-15s %-8s %-10s %-25s%n",
                    "ID", "Title", "Genre", "Length", "Archived", "Album");
            System.out.println("-".repeat(86));

            while (rs.next()) {
                hasRows = true;
                System.out.printf("%-5d %-28s %-15s %-8s %-10d %-25s%n",
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("genre"),
                        rs.getString("length"),
                        rs.getInt("is_archived"),
                        rs.getString("album_name"));
            }

            if (!hasRows) {
                System.out.println("No active songs found.");
            }
        } catch (SQLException e) {
            System.err.println("Error loading songs: " + e.getMessage());
        }
    }

    static void createSong(String title, String genre, String length, int albumId) {
        String sql = "INSERT INTO songs (title, genre, length, album_id) VALUES (?, ?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, title);
            pstmt.setString(2, genre);
            pstmt.setString(3, length);
            pstmt.setInt(4, albumId);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Song created successfully.");
                viewAllSongs();
            } else {
                System.out.println("Song was not created.");
            }
        } catch (SQLException e) {
            System.err.println("Error creating song (check if album_id exists): " + e.getMessage());
        }
    }

    static void updateSong(int id, String title, String genre, String length, int albumId) {
        String sql = """
                UPDATE songs
                SET title = ?, genre = ?, length = ?, album_id = ?
                WHERE id = ?
                """;

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, title);
            pstmt.setString(2, genre);
            pstmt.setString(3, length);
            pstmt.setInt(4, albumId);
            pstmt.setInt(5, id);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Song updated successfully.");
                viewAllSongs();
            } else {
                System.out.println("Song ID " + id + " was not found.");
            }
        } catch (SQLException e) {
            System.err.println("Error updating song: " + e.getMessage());
        }
    }

    static void deleteSong(int id) {
        String sql = "DELETE FROM songs WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Song deleted successfully.");
                viewAllSongs();
            } else {
                System.out.println("Song ID " + id + " was not found.");
            }
        } catch (SQLException e) {
            System.err.println("Error deleting song: " + e.getMessage());
        }
    }

    static void searchSongs(String keyword) {
        String sql = """
                SELECT songs.id, songs.title, songs.genre, songs.length,
                       songs.is_archived, albums.name AS album_name
                FROM songs
                JOIN albums ON songs.album_id = albums.id
                WHERE songs.title LIKE ? AND songs.is_archived = 0
                ORDER BY songs.id
                """;

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "%" + keyword + "%");

            try (ResultSet rs = pstmt.executeQuery()) {
                System.out.println("\n=== SONG SEARCH: \"" + keyword + "\" ===");
                boolean hasRows = false;
                System.out.printf("%-5s %-28s %-15s %-8s %-10s %-25s%n",
                        "ID", "Title", "Genre", "Length", "Archived", "Album");
                System.out.println("-".repeat(86));

                while (rs.next()) {
                    hasRows = true;
                    System.out.printf("%-5d %-28s %-15s %-8s %-10d %-25s%n",
                            rs.getInt("id"),
                            rs.getString("title"),
                            rs.getString("genre"),
                            rs.getString("length"),
                            rs.getInt("is_archived"),
                            rs.getString("album_name"));
                }

                if (!hasRows) {
                    System.out.println("No active songs matched \"" + keyword + "\".");
                }
            }
        } catch (SQLException e) {
            System.err.println("Error searching songs: " + e.getMessage());
        }
    }

    static void viewAllArchivedSongs() {
        String sql = """
                SELECT songs.id, songs.title, songs.genre, songs.length,
                       songs.is_archived, albums.name AS album_name
                FROM songs
                JOIN albums ON songs.album_id = albums.id
                WHERE songs.is_archived = 1
                ORDER BY songs.id
                """;

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n=== ARCHIVED SONGS ===");
            boolean hasRows = false;
            System.out.printf("%-5s %-28s %-15s %-8s %-10s %-25s%n",
                    "ID", "Title", "Genre", "Length", "Archived", "Album");
            System.out.println("-".repeat(86));

            while (rs.next()) {
                hasRows = true;
                System.out.printf("%-5d %-28s %-15s %-8s %-10d %-25s%n",
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("genre"),
                        rs.getString("length"),
                        rs.getInt("is_archived"),
                        rs.getString("album_name"));
            }

            if (!hasRows) {
                System.out.println("No archived songs found.");
            }
        } catch (SQLException e) {
            System.err.println("Error loading archived songs: " + e.getMessage());
        }
    }

    static void viewArchivedSongs() {
        viewAllArchivedSongs();
    }

    static void archiveSong(int id) {
        String sql = "UPDATE songs SET is_archived = 1 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Song ID " + id + " archived.");
                viewAllSongs();
            } else {
                System.out.println("Song ID " + id + " was not found.");
            }
        } catch (SQLException e) {
            System.err.println("Error archiving song: " + e.getMessage());
        }
    }

    static void restoreSong(int id) {
        String sql = "UPDATE songs SET is_archived = 0 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Song ID " + id + " restored.");
                viewAllSongs();
            } else {
                System.out.println("Song ID " + id + " was not found.");
            }
        } catch (SQLException e) {
            System.err.println("Error restoring song: " + e.getMessage());
        }
    }

    // =========================================================
    // OPTIONAL STRETCH GOAL
    // =========================================================

    static void viewAlbumById(int id) {
        String sql = """
                SELECT albums.id, albums.name, albums.year, albums.is_archived,
                       artists.name AS artist_name
                FROM albums
                JOIN artists ON albums.artist_id = artists.id
                WHERE albums.id = ?
                """;

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    System.out.printf("Album #%d: %s (%d) | Artist: %s | Archived: %d%n",
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getInt("year"),
                            rs.getString("artist_name"),
                            rs.getInt("is_archived"));
                } else {
                    System.out.println("Album ID " + id + " not found.");
                }
            }
        } catch (SQLException e) {
            System.err.println("Error fetching album by ID: " + e.getMessage());
        }
    }

    static void viewSongById(int id) {
        String sql = """
                SELECT songs.id, songs.title, songs.genre, songs.length,
                       songs.is_archived, albums.name AS album_name
                FROM songs
                JOIN albums ON songs.album_id = albums.id
                WHERE songs.id = ?
                """;

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    System.out.printf("Song #%d: %s | Genre: %s | Length: %s | Album: %s | Archived: %d%n",
                            rs.getInt("id"),
                            rs.getString("title"),
                            rs.getString("genre"),
                            rs.getString("length"),
                            rs.getString("album_name"),
                            rs.getInt("is_archived"));
                } else {
                    System.out.println("Song ID " + id + " not found.");
                }
            }
        } catch (SQLException e) {
            System.err.println("Error fetching song by ID: " + e.getMessage());
        }
    }
}