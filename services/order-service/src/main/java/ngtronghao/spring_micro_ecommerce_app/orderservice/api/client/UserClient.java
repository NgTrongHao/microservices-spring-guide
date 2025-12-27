package ngtronghao.spring_micro_ecommerce_app.orderservice.api.client;

import ngtronghao.spring_micro_ecommerce_app.orderservice.api.dto.UserResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Optional;
import java.util.UUID;

@FeignClient(
        name = "user-service",
        url = "${application.config.user-service-url}"
)
public interface UserClient {
    @GetMapping("/{userId}")
    Optional<UserResponse> getUserById(@PathVariable UUID userId);
}
