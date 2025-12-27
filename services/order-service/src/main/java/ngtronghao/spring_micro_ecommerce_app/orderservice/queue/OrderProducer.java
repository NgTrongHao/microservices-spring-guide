package ngtronghao.spring_micro_ecommerce_app.orderservice.queue;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ngtronghao.spring_micro_ecommerce_app.orderservice.queue.message.OrderCreatedMessage;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderProducer {
    private final KafkaTemplate<String, OrderCreatedMessage> orderKafkaTemplate;

    public void sendOrderCreatedEvent(String topic, OrderCreatedMessage orderCreatedMessage) {
        log.info("Sending message to topic {}: {}", topic, orderCreatedMessage);
        Message<OrderCreatedMessage> message = MessageBuilder
                .withPayload(orderCreatedMessage)
                .setHeader(KafkaHeaders.TOPIC, topic)
                .build();
        orderKafkaTemplate.send(message);
    }
}
