package ngtronghao.spring_micro_ecommerce_app.userservice.model.dto;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record UpdateUserRequest(
        @NotNull(message = "User ID must not be null")
        UUID id,
        String firstName,
        String lastName,
        String email
) {
}
