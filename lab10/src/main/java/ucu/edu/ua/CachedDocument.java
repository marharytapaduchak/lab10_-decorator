package ucu.edu.ua;

import lombok.SneakyThrows;

import java.sql.*;

public class CachedDocument extends AbstractDecorator {

    private final String uri;               // gcsPath або будь-який унікальний ключ
    private final String dbUrl = "jdbc:sqlite:data.db";

    public CachedDocument(Document document, String uri) {
        super(document);
        this.uri = uri;
        initTable(); // гарантуємо, що таблиця існує
    }

    @SneakyThrows
    private void initTable() {
        String createTableSQL = """
            CREATE TABLE IF NOT EXISTS messages (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                uri TEXT NOT NULL UNIQUE,
                text TEXT NOT NULL
            );
        """;

        try (Connection conn = DriverManager.getConnection(dbUrl);
             Statement stmt = conn.createStatement()) {
            stmt.execute(createTableSQL);
        }
    }

    @Override
    @SneakyThrows
    public String parse() {
        // 1. Спробувати витягнути з кешу
        String cached = getFromCache();
        if (cached != null) {
            System.out.println("Loaded from cache for uri = " + uri);
            return cached;
        }

        // 2. Якщо в кеші немає — викликати справжній документ (SmartDocument)
        String text = super.parse();

        // 3. Записати в кеш
        saveToCache(text);

        return text;
    }

    @SneakyThrows
    private String getFromCache() {
        String selectSQL = "SELECT text FROM messages WHERE uri = ? LIMIT 1";

        try (Connection conn = DriverManager.getConnection(dbUrl);
             PreparedStatement pstmt = conn.prepareStatement(selectSQL)) {

            pstmt.setString(1, uri);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("text");
                }
            }
        }
        return null;
    }

    @SneakyThrows
    private void saveToCache(String text) {
        String insertSQL = """
            INSERT INTO messages(uri, text)
            VALUES(?, ?)
            ON CONFLICT(uri) DO UPDATE SET text = excluded.text;
        """;

        try (Connection conn = DriverManager.getConnection(dbUrl);
             PreparedStatement pstmt = conn.prepareStatement(insertSQL)) {

            pstmt.setString(1, uri);
            pstmt.setString(2, text);
            pstmt.executeUpdate();
        }
    }
}
