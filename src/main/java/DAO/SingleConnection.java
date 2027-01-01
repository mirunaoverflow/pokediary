
package DAO;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;

import com.mysql.cj.jdbc.MysqlDataSource;

public class SingleConnection {

    private static Connection connection;

    private SingleConnection(
            String serverName,
            int port,
            String databaseName,
            String username,
            String password
    ) throws SQLException {

        MysqlDataSource dataSource = new MysqlDataSource();

        dataSource.setServerName(serverName);
        dataSource.setPort(port);
        dataSource.setDatabaseName(databaseName);
        dataSource.setUser(username);
        dataSource.setPassword(password);
        dataSource.setServerTimezone("UTC");

        connection = dataSource.getConnection();
    }

    public static Connection getInstance(
            String serverName,
            String databaseName,
            String username,
            String password
    ) throws SQLException {

        if (connection == null || connection.isClosed()) {
            new SingleConnection(
                    serverName, 3306, databaseName, username, password
            );
        }

        return connection;
    }

    public static Connection getInstance() throws SQLException {

        if (connection == null || connection.isClosed()) {

            Properties properties = new Properties();

            try (InputStream input = SingleConnection.class
                    .getClassLoader()
                    .getResourceAsStream("config.example.properties")) {

                if (input == null) {
                    throw new SQLException(
                            "Configuration file config.example.properties not found."
                    );
                }

                properties.load(input);

            } catch (IOException e) {
                throw new SQLException(
                        "Unable to read config.example.properties.", e
                );
            }

            String host = properties.getProperty("db.host");
            int port = Integer.parseInt(
                    properties.getProperty("db.port", "3306")
            );
            String databaseName = properties.getProperty("db.name");
            String username = properties.getProperty("db.user");
            String password = properties.getProperty("db.password");

            if (host == null || databaseName == null
                    || username == null || password == null) {
                throw new SQLException(
                        "Missing database configuration properties."
                );
            }

            new SingleConnection(
                    host, port, databaseName, username, password
            );
        }

        return connection;
    }

    public static void close() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
            connection = null;
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
