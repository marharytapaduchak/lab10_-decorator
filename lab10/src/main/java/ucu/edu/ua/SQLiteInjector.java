package ucu.edu.ua;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.UUID;

public class SQLiteInjector {
    public static void main(String[] args) {
        String url = "jdbc:sqlite:data.db"; // database file

        // SQL to create table if not exists
        String createTableSQL = """
            CREATE TABLE IF NOT EXISTS messages (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                uri TEXT NOT NULL,
                text TEXT NOT NULL
            );
        """;

        // SQL to insert a new row
        String insertSQL = "INSERT INTO messages(uri, text) VALUES(?, ?)";

        try (Connection conn = DriverManager.getConnection(url);
             Statement stmt = conn.createStatement()) {

            // Create table if not exists
            stmt.execute(createTableSQL);

            // Generate random data
            String randomUri = "https://example.com/" + UUID.randomUUID();
            String randomText = "Random text: " + UUID.randomUUID().toString().substring(0, 8);

            try (PreparedStatement pstmt = conn.prepareStatement(insertSQL)) {
                pstmt.setString(1, randomUri);
                pstmt.setString(2, randomText);
                pstmt.executeUpdate();
                System.out.println("Inserted: " + randomUri + " | " + randomText);
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
