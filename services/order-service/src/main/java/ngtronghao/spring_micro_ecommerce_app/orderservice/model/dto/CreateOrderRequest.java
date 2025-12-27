package ngtronghao.spring_micro_ecommerce_app.orderservice.model.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;
import java.util.UUID;

public record CreateOrderRequest(
        @NotNull(message = "Customer ID must not be null")
        UUID customerId,
        @NotEmpty(message = "Order must contain at least one item")
        List<OrderItemRequest> items
) {
}
