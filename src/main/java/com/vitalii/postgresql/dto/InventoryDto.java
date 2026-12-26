package com.vitalii.postgresql.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record InventoryDto(
        @Positive long storeId,
        @NotBlank String sku,
        @NotNull @Positive @Digits(integer = 10, fraction = 2) BigDecimal price,
        @PositiveOrZero(message = "кількість має бути 0 або більше") int quantity
) {}