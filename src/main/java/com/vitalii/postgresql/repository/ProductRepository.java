package com.vitalii.postgresql.repository;

import java.sql.Connection;
import java.sql.SQLException;

public class ProductRepository {
    public int insert(Connection connection, String sku, String name,
                      String categoryName) throws SQLException {
        String sql = """
                INSERT INTO products (sku, name, category_id)
                SELECT ?, ?, id
                FROM categories
                WHERE name = ?
                ON CONFLICT (sku) DO NOTHING
                """;

        try (var statement = connection.prepareStatement(sql)) {
            statement.setString(1, sku);
            statement.setString(2, name);
            statement.setString(3, categoryName);
            return statement.executeUpdate();
        }
    }
}