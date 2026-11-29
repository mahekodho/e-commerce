
package com.learn.ecommerce.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCConnection {

    private static final String URL =
            "jdbc:sqlite:ecommerce.db";

    private JDBCConnection() {
    }

    public static Connection getConnection()
            throws SQLException {

        Connection connection =
                DriverManager.getConnection(URL);

        try (Statement statement =
                     connection.createStatement()) {

            statement.execute("PRAGMA foreign_keys = ON");

            return connection;

        } catch (SQLException e) {

            connection.close();
            throw e;
        }
    }
}
