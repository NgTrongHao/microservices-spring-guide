package ngtronghao.spring_micro_ecommerce_app.productservice.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record CreateProductRequest(
        @NotBlank(message = "Product name must not be blank")
        String name,
        @NotBlank(message = "Product description must not be blank")
        String description,
        @NotNull(message = "Product price must not be null")
        @Positive(message = "Product price must be positive")
        BigDecimal price,
        @NotNull(message = "Product quantity must not be null")
        @Positive(message = "Product quantity must be positive")
        double quantity,
        @NotNull(message = "Category ID must not be null")
        Long categoryId
) {
}
