package co.istad.reaksmey.ecommerce.features.products.dto;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record PatchProductRequest(
        @Size(min = 2, max = 50)
        String name,

        @Positive
        BigDecimal price,

        @Positive
        Integer qty,

        @Positive
        Integer categoryId,

        Boolean isAvailable
) {
}
