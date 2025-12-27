package ngtronghao.spring_micro_ecommerce_app.orderservice.repository;

import ngtronghao.spring_micro_ecommerce_app.orderservice.model.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}