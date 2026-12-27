package com.vitalii.postgresql.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DatabaseConfig {

    private final String url;
    private final String username;
    private final String password;

    private DatabaseConfig(String url, String username, String password) {
        this.url = url;
        this.username = username;
        this.password = password;
    }

    public static DatabaseConfig fromEnvironment() {
        return new DatabaseConfig(
                getRequiredEnv("DB_URL"),
                getRequiredEnv("DB_USER"),
                getRequiredEnv("DB_PASSWORD")
        );
    }

    private static String getRequiredEnv(String name) {
        String value = System.getenv(name);

        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Environment variable %s is missing or blank".formatted(name));
        }
        return value;
    }

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }
}