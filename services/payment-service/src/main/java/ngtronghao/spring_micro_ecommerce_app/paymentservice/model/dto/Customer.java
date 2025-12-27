package ngtronghao.spring_micro_ecommerce_app.paymentservice.model.dto;

public record Customer(
        Long id,
        String firstName,
        String lastName,
        String email
) {
}
