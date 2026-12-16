package com.vitalii.postgresql;

import jakarta.validation.Validation;
import org.hibernate.validator.messageinterpolation.ParameterMessageInterpolator;

import java.math.BigDecimal;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws SQLException {
        String url = "jdbc:postgresql://127.0.0.1:5432/store_inventory";
        String user = "postgres";
        String password = System.getenv("DB_PASSWORD");

        if (password == null || password.isEmpty()) {
            System.err.println("Задай змінну середовища DB_PASSWORD.");
            return;
        }

        var dto = new InventoryDto(
                1L, "HAMMER-001", new BigDecimal("299.90"), 5);

        try (var factory = Validation.byDefaultProvider()
                .configure()
                .messageInterpolator(new ParameterMessageInterpolator())
                .buildValidatorFactory()) {

            var violations = factory.getValidator().validate(dto);

            if (!violations.isEmpty()) {
                for (var violation : violations) {
                    System.out.printf("%s: %s%n",
                            violation.getPropertyPath(), violation.getMessage());
                }
                return;
            }

            try (var connection = DriverManager.getConnection(url, user, password)) {
                int inserted = new InventoryRepository().insert(connection, dto);
                System.out.println("Додано залишків: " + inserted);
            }
        }
    }
}