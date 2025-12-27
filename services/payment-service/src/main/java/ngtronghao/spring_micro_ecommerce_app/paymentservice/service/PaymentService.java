package ngtronghao.spring_micro_ecommerce_app.paymentservice.service;

import lombok.RequiredArgsConstructor;
import ngtronghao.spring_micro_ecommerce_app.paymentservice.kafka.PaymentProducer;
import ngtronghao.spring_micro_ecommerce_app.paymentservice.kafka.message.PaymentCreatedMessage;
import ngtronghao.spring_micro_ecommerce_app.paymentservice.model.dto.PaymentRequest;
import ngtronghao.spring_micro_ecommerce_app.paymentservice.model.mapper.PaymentMapper;
import ngtronghao.spring_micro_ecommerce_app.paymentservice.repository.PaymentRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentService {
    private final PaymentRepository paymentRepository;
    private final PaymentMapper paymentMapper;
    private final PaymentProducer paymentProducer;

    public String createPayment(PaymentRequest request) {
        var payment = paymentMapper.toPayment(request);

        paymentProducer.sendPaymentCreatedMessage(
                "payment-created-topic",
                PaymentCreatedMessage.builder()
                        .orderReference(request.orderReference())
                        .totalAmount(request.totalAmount())
                        .customerEmail(request.customer().email())
                        .customerFirstName(request.customer().firstName())
                        .customerLastName(request.customer().lastName())
                        .build()
        );

        var savedPayment = paymentRepository.save(payment);
        return savedPayment.getId();
    }
}
