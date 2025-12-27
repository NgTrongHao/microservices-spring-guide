package ngtronghao.spring_micro_ecommerce_app.userservice.model.mapper;

import ngtronghao.spring_micro_ecommerce_app.userservice.model.dto.UserResponse;
import ngtronghao.spring_micro_ecommerce_app.userservice.model.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public UserResponse toUserResponse(User user) {
        return UserResponse.builder()
                .userId(user.getUserId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .build();
    }
}
