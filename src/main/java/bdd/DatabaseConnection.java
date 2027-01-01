package bdd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL = System.getenv()
            .getOrDefault(
                    "POKEDIARY_DB_URL",
                    "jdbc:mysql://localhost:3306/pokediary?useSSL=false&serverTimezone=UTC"
            );

    private static final String USER =
            System.getenv("POKEDIARY_DB_USER");

    private static final String PASSWORD =
            System.getenv("POKEDIARY_DB_PASSWORD");

    private DatabaseConnection() { }

    public static Connection getConnection() throws SQLException {
        if (USER == null || PASSWORD == null) {
            throw new SQLException(
                    "Missing database environment variables."
            );
        }

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}