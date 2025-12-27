package ngtronghao.spring_micro_ecommerce_app.userservice.model.dto;

import lombok.Builder;

import java.util.UUID;

@Builder
public record UserResponse(
        UUID userId,
        String firstName,
        String lastName,
        String email
) {
}
