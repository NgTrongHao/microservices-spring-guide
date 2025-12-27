package ngtronghao.spring_micro_ecommerce_app.orderservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ngtronghao.spring_micro_ecommerce_app.orderservice.model.dto.CreateOrderRequest;
import ngtronghao.spring_micro_ecommerce_app.orderservice.model.dto.OrderResponse;
import ngtronghao.spring_micro_ecommerce_app.orderservice.service.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
class OrderController {
    private final OrderService orderService;

    @PostMapping
    public OrderResponse createOrder(@RequestBody @Valid CreateOrderRequest request) {
        return orderService.createOrder(request);
    }

    @GetMapping("/{orderId}")
    public OrderResponse getOrderById(@PathVariable Long orderId) {
        return orderService.getOrderById(orderId);
    }
}
