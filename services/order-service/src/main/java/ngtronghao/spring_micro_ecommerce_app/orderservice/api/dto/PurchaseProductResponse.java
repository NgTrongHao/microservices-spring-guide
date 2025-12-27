package ngtronghao.spring_micro_ecommerce_app.orderservice.api.dto;

import java.math.BigDecimal;

public record PurchaseProductResponse(
        Long productId,
        Double purchasedQuantity,
        BigDecimal price
) {
}
