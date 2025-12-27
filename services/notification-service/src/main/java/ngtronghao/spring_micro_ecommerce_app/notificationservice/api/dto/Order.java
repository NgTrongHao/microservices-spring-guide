package ngtronghao.spring_micro_ecommerce_app.notificationservice.api.dto;

import java.math.BigDecimal;

public record Order(
        String orderReference,
        BigDecimal totalAmount,
        Customer customer
) {
}
