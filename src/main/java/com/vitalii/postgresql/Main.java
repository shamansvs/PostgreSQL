package com.vitalii.postgresql;

import com.vitalii.postgresql.config.DatabaseConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    private static final Logger log = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        log.info("Application started");

        try (Connection connection = DatabaseConfig.fromEnvironment().getConnection()) {

            log.info("Database connection established");
            log.debug("AutoCommit enabled: {}", connection.getAutoCommit());

        } catch (IllegalStateException e) {
            log.error("Configuration error: {}", e.getMessage());
            System.exit(1);

        } catch (SQLException e) {
            log.error("Database error. SQLState={}, errorCode={}",
                    e.getSQLState(), e.getErrorCode());
            System.exit(1);
        }

        log.info("Application finished");
    }
}