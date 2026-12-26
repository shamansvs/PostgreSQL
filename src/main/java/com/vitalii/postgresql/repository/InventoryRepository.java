package com.vitalii.postgresql.repository;

import com.vitalii.postgresql.dto.InventoryDto;

import java.sql.Connection;
import java.sql.SQLException;

public class InventoryRepository {
    public int insert(Connection connection, InventoryDto dto) throws SQLException {
        String sql = """
                INSERT INTO store_inventory (store_id, product_id, price, quantity)
                SELECT ?, p.id, ?, ?
                FROM products AS p
                WHERE p.sku = ?
                ON CONFLICT (store_id, product_id) DO NOTHING
                """;

        try (var statement = connection.prepareStatement(sql)) {
            statement.setLong(1, dto.storeId());
            statement.setBigDecimal(2, dto.price());
            statement.setInt(3, dto.quantity());
            statement.setString(4, dto.sku());
            return statement.executeUpdate();
        }
    }
}