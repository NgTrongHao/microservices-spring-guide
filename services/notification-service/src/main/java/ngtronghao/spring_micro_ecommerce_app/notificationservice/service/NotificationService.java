package ngtronghao.spring_micro_ecommerce_app.notificationservice.service;

import lombok.RequiredArgsConstructor;
import ngtronghao.spring_micro_ecommerce_app.notificationservice.model.entity.Notification;
import ngtronghao.spring_micro_ecommerce_app.notificationservice.repository.NotificationRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationService {
    private final NotificationRepository notificationRepository;

    public void save(Notification notification) {
        notificationRepository.save(notification);
    }
}
