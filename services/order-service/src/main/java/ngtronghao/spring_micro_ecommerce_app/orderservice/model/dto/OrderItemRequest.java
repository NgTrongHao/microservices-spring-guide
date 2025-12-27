package ngtronghao.spring_micro_ecommerce_app.orderservice.model.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record OrderItemRequest(
        @NotNull(message = "Product ID must not be null")
        Long productId,
        @NotNull(message = "Quantity must not be null")
        @Positive(message = "Quantity must be positive")
        Double quantity
) {
}
