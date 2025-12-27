package ngtronghao.spring_micro_ecommerce_app.notificationservice.queue;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ngtronghao.spring_micro_ecommerce_app.notificationservice.api.dto.Order;
import ngtronghao.spring_micro_ecommerce_app.notificationservice.api.dto.Payment;
import ngtronghao.spring_micro_ecommerce_app.notificationservice.model.entity.Notification;
import ngtronghao.spring_micro_ecommerce_app.notificationservice.model.entity.NotificationType;
import ngtronghao.spring_micro_ecommerce_app.notificationservice.service.EmailService;
import ngtronghao.spring_micro_ecommerce_app.notificationservice.service.NotificationService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationConsumer {
    private final NotificationService notificationService;
    private final EmailService emailService;

    @KafkaListener(
            topics = "${app.kafka.topic.payment-created}"
    )
    private void consumePaymentCreatedEvent(
            Payment payment
    ) {
        log.info("Received PaymentCreatedMessage: {}", payment);
        // Process the message, e.g., save notification to DB or send email
        notificationService.save(
                Notification.builder()
                        .type(NotificationType.PAYMENT_SUCCESS)
                        .payment(payment)
                        .timestamp(Instant.now())
                        .build()
        );
        emailService.sendPaymentSuccessEmail(payment);
    }

    @KafkaListener(
//            topics = "${app.kafka.topic.order-created}"
            topics = "order-created-topic"
    )
    private void consumeOrderCreatedEvent(
            Order order
    ) {
        log.info("Received OrderCreatedMessage: {}", order);
        // Process the message, e.g., save notification to DB or send email
        notificationService.save(
                Notification.builder()
                        .type(NotificationType.ORDER_CREATED)
                        .order(order)
                        .timestamp(Instant.now())
                        .build()
        );
        emailService.sendOrderCreatedEmail(order);
    }
}
