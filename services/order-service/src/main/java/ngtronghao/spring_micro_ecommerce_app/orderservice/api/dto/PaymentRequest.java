package ngtronghao.spring_micro_ecommerce_app.orderservice.api.dto;

import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record PaymentRequest(
        Long orderId,
        String orderReference,
        BigDecimal totalAmount,
        UserResponse customer
) {
}
