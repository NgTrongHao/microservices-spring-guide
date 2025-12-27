package ngtronghao.spring_micro_ecommerce_app.orderservice.api.client;

import ngtronghao.spring_micro_ecommerce_app.orderservice.api.dto.PaymentRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(
        name = "payment-service",
        url = "${application.config.payment-service-url}"
)
public interface PaymentClient {
    @PostMapping("/create")
    String createPayment(@RequestBody PaymentRequest request);
}
