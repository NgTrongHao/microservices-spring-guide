package ngtronghao.spring_micro_ecommerce_app.productservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ngtronghao.spring_micro_ecommerce_app.productservice.model.dto.CreateProductRequest;
import ngtronghao.spring_micro_ecommerce_app.productservice.model.dto.ProductResponse;
import ngtronghao.spring_micro_ecommerce_app.productservice.model.dto.PurchaseProductRequest;
import ngtronghao.spring_micro_ecommerce_app.productservice.model.dto.PurchaseProductResponse;
import ngtronghao.spring_micro_ecommerce_app.productservice.service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
class ProductController {
    private final ProductService productService;

    @PostMapping
    public ProductResponse create(@RequestBody @Valid CreateProductRequest request) {
        return productService.createProduct(request);
    }

    @GetMapping
    public Page<ProductResponse> findAll(Pageable pageable) {
        return productService.getProducts(pageable);
    }

    @GetMapping("/{id}")
    public ProductResponse findById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    @PostMapping("/purchase" )
    public List<PurchaseProductResponse> purchaseProducts(@RequestBody @Valid List<PurchaseProductRequest> request) {
        return productService.purchaseProducts(request);
    }
}
