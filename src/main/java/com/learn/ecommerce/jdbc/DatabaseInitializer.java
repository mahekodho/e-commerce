
package com.learn.ecommerce.jdbc;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseInitializer {

    private static final String SCHEMA_FILE =
            "database/schema.sql";

    private static final String DATA_FILE =
            "database/data.sql";

    private DatabaseInitializer() {
        // Prevent object creation
    }

    public static void initialize() {

        try (Connection connection =
                     JDBCConnection.getConnection()) {

            // Enable SQLite foreign key constraints
            try (Statement statement =
                         connection.createStatement()) {
                statement.execute("PRAGMA foreign_keys = ON");
            }

            // Start transaction
            connection.setAutoCommit(false);

            try {

                // Create database tables
                executeSqlFile(connection, SCHEMA_FILE);

                // Insert initial data
                executeSqlFile(connection, DATA_FILE);

                // Save changes
                connection.commit();

                System.out.println(
                    "Database initialized successfully!"
                );

            } catch (Exception e) {

                // Undo changes if something fails
                connection.rollback();

                throw e;
            }

        } catch (Exception e) {

            System.err.println(
                "Database initialization failed!"
            );

            e.printStackTrace();
        }
    }

    private static void executeSqlFile(
            Connection connection,
            String filePath
    ) throws IOException, SQLException {

        String sql = loadSqlFile(filePath);

        // Split SQL file into individual statements
        String[] statements = sql.split(";");

        try (Statement statement =
                     connection.createStatement()) {

            for (String query : statements) {

                query = query.trim();

                if (!query.isEmpty()) {
                    statement.execute(query);
                }
            }
        }
    }

    private static String loadSqlFile(
            String filePath
    ) throws IOException {

        try (InputStream inputStream =
                     DatabaseInitializer.class
                         .getClassLoader()
                         .getResourceAsStream(filePath)) {

            if (inputStream == null) {
                throw new IOException(
                    "SQL file not found: " + filePath
                );
            }

            return new String(
                inputStream.readAllBytes(),
                StandardCharsets.UTF_8
            );
        }
    }
}
