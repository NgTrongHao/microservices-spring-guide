package ngtronghao.spring_micro_ecommerce_app.notificationservice.api.dto;

import java.math.BigDecimal;

public record Payment(
        String orderReference,
        BigDecimal totalAmount,
        String customerFirstName,
        String customerLastName,
        String customerEmail
) {
}
