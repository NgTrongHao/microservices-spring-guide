package ngtronghao.spring_micro_ecommerce_app.paymentservice.kafka.message;

import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record PaymentCreatedMessage (
        String orderReference,
        BigDecimal totalAmount,
        String customerFirstName,
        String customerLastName,
        String customerEmail
){
}
