package ngtronghao.spring_micro_ecommerce_app.orderservice.queue.message;

import ngtronghao.spring_micro_ecommerce_app.orderservice.api.dto.UserResponse;

import java.math.BigDecimal;

public record OrderCreatedMessage(
        String orderReference,
        BigDecimal totalAmount,
        UserResponse customer
) {
}
