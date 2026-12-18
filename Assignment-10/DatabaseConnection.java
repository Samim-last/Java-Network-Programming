package networkassignment.pkg10;

import java.sql.*;

public class DatabaseConnection {

    private static final String URL =
            "jdbc:sqlite:students.db";

    public static Connection connect()
            throws SQLException {

        return DriverManager.getConnection(URL);
    }

    public static void initialize()
            throws SQLException {

        String sql = "CREATE TABLE IF NOT EXISTS students ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "name TEXT NOT NULL, "
                + "email TEXT UNIQUE NOT NULL, "
                + "department TEXT, "
                + "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP"
                + ")";

        try (Connection con = connect();
             Statement stmt = con.createStatement()) {

            stmt.execute(sql);

            System.out.println("Database initialized successfully.");
        }
    }
}
    
}
