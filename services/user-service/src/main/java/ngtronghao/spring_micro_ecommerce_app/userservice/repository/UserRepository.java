package ngtronghao.spring_micro_ecommerce_app.userservice.repository;

import ngtronghao.spring_micro_ecommerce_app.userservice.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID>, JpaSpecificationExecutor<User> {
}