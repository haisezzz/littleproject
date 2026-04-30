package littleproject.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseManager {
    private static final String URL = "jdbc:sqlite:leisurecenter.db";

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void initialize() {
        String members = """
                CREATE TABLE IF NOT EXISTS members (
                    id TEXT PRIMARY KEY,
                    name TEXT NOT NULL,
                    email TEXT NOT NULL,
                    age INTEGER NOT NULL
                );""";

        String activities = """
                CREATE TABLE IF NOT EXISTS activities (
                    id INTEGER PRIMARY KEY,
                    type TEXT NOT NULL,
                    name TEXT NOT NULL,
                    maxPpl INTEGER NOT NULL,
                    price REAL NOT NULL,
                    date TEXT NOT NULL
                );""";

        String bookings = """
                CREATE TABLE IF NOT EXISTS bookings (
                    bookingId INTEGER PRIMARY KEY,
                    memberId TEXT NOT NULL,
                    activityId INTEGER NOT NULL,
                    dateTime TEXT NOT NULL
                );""";

        try (Connection conn = connect(); Statement stmt = conn.createStatement()) {
            stmt.execute(members);
            stmt.execute(activities);
            stmt.execute(bookings);
            System.out.println("Database initialized.");
        } catch (SQLException e) {
            System.out.println("ERROR initializing database: " + e.getMessage());
        }
    }
}