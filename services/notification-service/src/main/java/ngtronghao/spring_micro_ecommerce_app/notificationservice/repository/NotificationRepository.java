package ngtronghao.spring_micro_ecommerce_app.notificationservice.repository;

import ngtronghao.spring_micro_ecommerce_app.notificationservice.model.entity.Notification;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface NotificationRepository extends MongoRepository<Notification, String> {
}
