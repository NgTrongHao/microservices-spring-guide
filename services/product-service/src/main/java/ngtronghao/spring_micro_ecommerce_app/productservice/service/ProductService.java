package ngtronghao.spring_micro_ecommerce_app.productservice.service;

import lombok.RequiredArgsConstructor;
import ngtronghao.spring_micro_ecommerce_app.productservice.exception.ProductNotFoundException;
import ngtronghao.spring_micro_ecommerce_app.productservice.model.dto.CreateProductRequest;
import ngtronghao.spring_micro_ecommerce_app.productservice.model.dto.ProductResponse;
import ngtronghao.spring_micro_ecommerce_app.productservice.model.dto.PurchaseProductRequest;
import ngtronghao.spring_micro_ecommerce_app.productservice.model.dto.PurchaseProductResponse;
import ngtronghao.spring_micro_ecommerce_app.productservice.model.mapper.ProductMapper;
import ngtronghao.spring_micro_ecommerce_app.productservice.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import static java.lang.String.format;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductResponse createProduct(CreateProductRequest request) {
        var product = productRepository.save(productMapper.toProduct(request));
        return productMapper.toProductResponse(product);
    }

    public ProductResponse getProductById(Long id) {
        return productRepository.findById(id)
                .map(productMapper::toProductResponse)
                .orElseThrow(() -> new ProductNotFoundException(format("No product found with id: %d", id)));
    }

    public Page<ProductResponse> getProducts(Pageable pageable) {
        return productRepository.findAll(pageable)
                .map(productMapper::toProductResponse);
    }

    public List<PurchaseProductResponse> purchaseProducts(List<PurchaseProductRequest> request) {
        var productIds = request.stream()
                .map(PurchaseProductRequest::productId)
                .toList();
        if (productIds.isEmpty()) {
            throw new IllegalArgumentException("Product IDs list cannot be empty");
        }
        var products = productRepository.findAllById(productIds);
        if (productIds.size() != products.size()) {
            throw new ProductNotFoundException("One or more products not found for the given IDs");
        }

        var productsResponse = new ArrayList<PurchaseProductResponse>();
        for (var purchaseRequest : request) {
            var product = products.stream()
                    .filter(p -> p.getId().equals(purchaseRequest.productId()))
                    .findFirst()
                    .orElseThrow(() -> new ProductNotFoundException(
                            format("Product not found for id: %d", purchaseRequest.productId())
                    ));
            if (product.getAvailableQuantity() < purchaseRequest.quantity()) {
                throw new IllegalArgumentException(
                        format("Insufficient quantity for product id: %d", purchaseRequest.productId())
                );
            }
            product.setAvailableQuantity(product.getAvailableQuantity() - purchaseRequest.quantity());
            productRepository.save(product);
            productsResponse.add(
                    PurchaseProductResponse.builder()
                            .productId(product.getId())
                            .purchasedQuantity(purchaseRequest.quantity())
                            .price(product.getPrice())
                            .build()
            );
        }
        return productsResponse;
    }
}
