package ngtronghao.spring_micro_ecommerce_app.orderservice.api.dto;

import java.util.UUID;

public record UserResponse(
        UUID userId,
        String firstName,
        String lastName,
        String email
) {
}
