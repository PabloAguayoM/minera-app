package com.minera.dao;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseInitializer {
    private static final Path SQL_FILE = Paths.get("src", "main", "resources", "database.sql");

    public void inicializar() {
        try (Connection connection = DatabaseConnection.getConnection()) {
            if (connection == null) {
                return;
            }

            String script = Files.readString(SQL_FILE, StandardCharsets.UTF_8);
            try (Statement statement = connection.createStatement()) {
                for (String sql : script.split(";")) {
                    String sentencia = sql.trim();
                    if (!sentencia.isEmpty()) {
                        statement.execute(sentencia);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("No se pudo leer database.sql: " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("No se pudo inicializar SQLite: " + e.getMessage());
        }
    }
}
