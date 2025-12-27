package ngtronghao.spring_micro_ecommerce_app.userservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ngtronghao.spring_micro_ecommerce_app.userservice.model.dto.CreateUserRequest;
import ngtronghao.spring_micro_ecommerce_app.userservice.model.dto.UpdateUserRequest;
import ngtronghao.spring_micro_ecommerce_app.userservice.model.dto.UserResponse;
import ngtronghao.spring_micro_ecommerce_app.userservice.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
class UserController {
    private final UserService userService;

    @PostMapping
    public UserResponse createUser(@RequestBody @Valid CreateUserRequest request) {
        return userService.createUser(request);
    }

    @GetMapping("/{id}")
    public UserResponse getUserById(@PathVariable UUID id) {
        return userService.getUserById(id);
    }

    @GetMapping
    public Page<UserResponse> getUsers(Pageable pageable) {
        return userService.getUsers(pageable);
    }

    @PutMapping
    public void updateUser(@RequestBody @Valid UpdateUserRequest request) {
        userService.updateUser(request);
    }
}
