package ngtronghao.spring_micro_ecommerce_app.notificationservice.model.entity;

import lombok.*;
import ngtronghao.spring_micro_ecommerce_app.notificationservice.api.dto.Order;
import ngtronghao.spring_micro_ecommerce_app.notificationservice.api.dto.Payment;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "notifications")
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Notification {
    @Id
    private String id;
    private NotificationType type;
    private Instant timestamp;
    private Order order;
    private Payment payment;
}
