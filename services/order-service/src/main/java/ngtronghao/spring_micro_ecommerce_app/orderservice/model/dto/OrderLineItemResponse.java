package ngtronghao.spring_micro_ecommerce_app.orderservice.model.dto;

import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record OrderLineItemResponse(
        Long productId,
        BigDecimal price,
        Double quantity
) {
}
