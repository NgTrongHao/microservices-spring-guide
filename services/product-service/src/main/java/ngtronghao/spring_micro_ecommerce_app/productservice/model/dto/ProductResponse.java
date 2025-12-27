package ngtronghao.spring_micro_ecommerce_app.productservice.model.dto;

import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record ProductResponse(
        Long id,
        String name,
        String description,
        BigDecimal price,
        Double availableQuantity,
        CategoryResponse category
) {
}
