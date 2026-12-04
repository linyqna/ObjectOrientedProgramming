package backend;

import java.sql.Connection;
import java.sql.DriverManager;

public class KoneksiDB {
    private static final String URL = "jdbc:postgresql://localhost:5433/db_perpus";
    private static final String USER = "postgres";
    private static final String PASS = "12345678";

    public static Connection getConnection() {
        try {
            Class.forName("org.postgresql.Driver");
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (Exception e) {
            System.out.println("Connection failed: " + e.getMessage());
            return null;
        }
    }
}
