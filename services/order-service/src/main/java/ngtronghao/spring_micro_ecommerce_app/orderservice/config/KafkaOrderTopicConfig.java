package ngtronghao.spring_micro_ecommerce_app.orderservice.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaOrderTopicConfig {
    @Bean
    public NewTopic orderTopic() {
        return new NewTopic("order-created-topic", 1, (short) 1);
    }
}
