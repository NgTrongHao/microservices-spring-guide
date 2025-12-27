package ngtronghao.spring_micro_ecommerce_app.paymentservice.model.dto;

import java.math.BigDecimal;

public record PaymentRequest(
        Long orderId,
        String orderReference,
        BigDecimal totalAmount,
        Customer customer
) {
}
