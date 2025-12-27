package ngtronghao.spring_micro_ecommerce_app.paymentservice.repository;

import ngtronghao.spring_micro_ecommerce_app.paymentservice.model.entity.Payment;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PaymentRepository extends MongoRepository<Payment, String> {
}
