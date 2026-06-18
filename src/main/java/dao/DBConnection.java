package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // Defaulting to postgres/postgres on localhost. Adjust if needed.
    private static final String URL = "jdbc:postgresql://localhost:5433/rndl";
    private static final String USER = "postgres";
    private static final String PASSWORD = "moonriver";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
