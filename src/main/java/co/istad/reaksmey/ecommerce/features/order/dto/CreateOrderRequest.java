package co.istad.reaksmey.ecommerce.features.order.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record CreateOrderRequest(

        String remark,
        @NotEmpty(message = "Order must be at least one item")
        List<@NotNull OrderLineDto> orderLines

) {
}
