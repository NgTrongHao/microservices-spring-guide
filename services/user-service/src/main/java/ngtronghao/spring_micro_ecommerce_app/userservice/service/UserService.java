package ngtronghao.spring_micro_ecommerce_app.userservice.service;

import io.micrometer.common.util.StringUtils;
import lombok.RequiredArgsConstructor;
import ngtronghao.spring_micro_ecommerce_app.userservice.exception.UserNotFoundException;
import ngtronghao.spring_micro_ecommerce_app.userservice.model.dto.CreateUserRequest;
import ngtronghao.spring_micro_ecommerce_app.userservice.model.dto.UpdateUserRequest;
import ngtronghao.spring_micro_ecommerce_app.userservice.model.dto.UserResponse;
import ngtronghao.spring_micro_ecommerce_app.userservice.model.entity.User;
import ngtronghao.spring_micro_ecommerce_app.userservice.model.mapper.UserMapper;
import ngtronghao.spring_micro_ecommerce_app.userservice.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

import static java.lang.String.format;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserResponse createUser(CreateUserRequest request) {
        User user = User.builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .build();
        return userMapper.toUserResponse(userRepository.save(user));
    }

    public Page<UserResponse> getUsers(Pageable pageable) {
        return userRepository.findAll(pageable)
                .map(userMapper::toUserResponse);
    }

    public UserResponse getUserById(UUID id) {
        return userMapper.toUserResponse(getUserEntityById(id));
    }

    public void updateUser(UpdateUserRequest request) {
        User user = getUserEntityById(request.id());
        mergeUserData(user, request);
        userRepository.save(user);
    }

    private User getUserEntityById(UUID id) {
        return userRepository.findById(id).orElseThrow(
                () -> new UserNotFoundException(format("No user found with id: %s", id))
        );
    }

    private void mergeUserData(User user, UpdateUserRequest request) {
        if (StringUtils.isNotBlank(request.firstName())) {
            user.setFirstName(request.firstName());
        }
        if (StringUtils.isNotBlank(request.lastName())) {
            user.setLastName(request.lastName());
        }
        if (StringUtils.isNotBlank(request.email())) {
            user.setEmail(request.email());
        }
    }
}
