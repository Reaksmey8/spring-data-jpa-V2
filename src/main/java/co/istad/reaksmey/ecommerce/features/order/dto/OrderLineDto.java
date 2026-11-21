package co.istad.reaksmey.ecommerce.features.order.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Builder;

@Builder
public record OrderLineDto(
        @NotBlank(message = "Product Code required")
        @Size(max = 255)
        String productCode,
        @Positive
        Integer qty,
        @Min(0)
        Float discount
) {
}
