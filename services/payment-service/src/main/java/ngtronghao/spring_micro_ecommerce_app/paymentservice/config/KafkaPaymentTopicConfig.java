package ngtronghao.spring_micro_ecommerce_app.paymentservice.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaPaymentTopicConfig {
    @Bean
    public NewTopic paymentTopic() {
        return new NewTopic("payment-created-topic", 1, (short) 1);
    }
}
