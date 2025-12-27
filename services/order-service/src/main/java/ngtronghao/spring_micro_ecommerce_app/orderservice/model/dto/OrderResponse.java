package ngtronghao.spring_micro_ecommerce_app.orderservice.model.dto;

import lombok.Builder;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Builder
public record OrderResponse(
        Long orderId,
        String reference,
        UUID customerId,
        BigDecimal totalAmount,
        List<OrderLineItemResponse> orderLineItems
) {
}
