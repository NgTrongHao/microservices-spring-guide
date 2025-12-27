package ngtronghao.spring_micro_ecommerce_app.productservice.model.dto;

import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record PurchaseProductResponse(
        Long productId,
        Double purchasedQuantity,
        BigDecimal price
) {
}
