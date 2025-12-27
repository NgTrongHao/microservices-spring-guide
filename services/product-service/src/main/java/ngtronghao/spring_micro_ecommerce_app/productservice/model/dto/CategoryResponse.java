package ngtronghao.spring_micro_ecommerce_app.productservice.model.dto;

import lombok.Builder;

@Builder
public record CategoryResponse(
        Long id,
        String name
) {
}
