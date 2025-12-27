package ngtronghao.spring_micro_ecommerce_app.paymentservice.model.mapper;

import ngtronghao.spring_micro_ecommerce_app.paymentservice.model.dto.PaymentRequest;
import ngtronghao.spring_micro_ecommerce_app.paymentservice.model.entity.Payment;
import org.springframework.stereotype.Service;

@Service
public class PaymentMapper {
    public Payment toPayment(PaymentRequest paymentRequest) {
        return Payment.builder()
                .orderId(paymentRequest.orderId())
                .amount(paymentRequest.totalAmount())
                .build();
    }
}
