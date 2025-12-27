package ngtronghao.spring_micro_ecommerce_app.notificationservice.api.dto;

import java.util.UUID;

public record Customer(
        UUID userId,
        String firstName,
        String lastName,
        String email
) {
}
