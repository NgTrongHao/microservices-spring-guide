package ngtronghao.spring_micro_ecommerce_app.productservice.model.mapper;

import jakarta.validation.constraints.NotNull;
import ngtronghao.spring_micro_ecommerce_app.productservice.model.dto.CategoryResponse;
import ngtronghao.spring_micro_ecommerce_app.productservice.model.dto.CreateProductRequest;
import ngtronghao.spring_micro_ecommerce_app.productservice.model.dto.ProductResponse;
import ngtronghao.spring_micro_ecommerce_app.productservice.model.entity.Category;
import ngtronghao.spring_micro_ecommerce_app.productservice.model.entity.Product;
import org.springframework.stereotype.Service;

@Service
public class ProductMapper {
    public ProductResponse toProductResponse(@NotNull Product product) {
        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .availableQuantity(product.getAvailableQuantity())
                .category(
                        CategoryResponse.builder()
                                .id(product.getCategory().getId())
                                .name(product.getCategory().getName())
                                .build()
                )
                .build();
    }

    public Product toProduct(CreateProductRequest request) {
        return Product.builder()
                .name(request.name())
                .description(request.description())
                .price(request.price())
                .availableQuantity(request.quantity())
                .category(
                        Category.builder()
                                .id(request.categoryId())
                                .build()
                )
                .build();
    }
}
