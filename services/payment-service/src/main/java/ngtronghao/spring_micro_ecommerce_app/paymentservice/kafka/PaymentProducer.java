package ngtronghao.spring_micro_ecommerce_app.paymentservice.kafka;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ngtronghao.spring_micro_ecommerce_app.paymentservice.kafka.message.PaymentCreatedMessage;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentProducer {
    private final KafkaTemplate<String, PaymentCreatedMessage> paymentKafkaTemplate;

    public void sendPaymentCreatedMessage(String topic, PaymentCreatedMessage paymentCreatedMessage) {
        log.info("Sending PaymentCreatedMessage: {}", paymentCreatedMessage);
        Message<PaymentCreatedMessage> message = MessageBuilder
                .withPayload(paymentCreatedMessage)
                .setHeader(KafkaHeaders.TOPIC, topic)
                .build();
        paymentKafkaTemplate.send(message);
    }
}
