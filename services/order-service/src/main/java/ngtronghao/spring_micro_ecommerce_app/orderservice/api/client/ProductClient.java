package ngtronghao.spring_micro_ecommerce_app.orderservice.api.client;

import ngtronghao.spring_micro_ecommerce_app.orderservice.api.dto.PurchaseProductResponse;
import ngtronghao.spring_micro_ecommerce_app.orderservice.model.dto.OrderItemRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@FeignClient(
        name = "product-service",
        url = "${application.config.product-service-url}"
)
public interface ProductClient {
    @PostMapping("/purchase")
    List<PurchaseProductResponse> purchaseProducts(List<OrderItemRequest> request);
}
