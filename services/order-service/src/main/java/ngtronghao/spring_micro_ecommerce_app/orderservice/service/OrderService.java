package ngtronghao.spring_micro_ecommerce_app.orderservice.service;

import feign.FeignException;
import lombok.RequiredArgsConstructor;
import ngtronghao.spring_micro_ecommerce_app.orderservice.api.client.PaymentClient;
import ngtronghao.spring_micro_ecommerce_app.orderservice.api.client.ProductClient;
import ngtronghao.spring_micro_ecommerce_app.orderservice.api.client.UserClient;
import ngtronghao.spring_micro_ecommerce_app.orderservice.api.dto.PaymentRequest;
import ngtronghao.spring_micro_ecommerce_app.orderservice.exception.NotFoundException;
import ngtronghao.spring_micro_ecommerce_app.orderservice.model.dto.CreateOrderRequest;
import ngtronghao.spring_micro_ecommerce_app.orderservice.model.dto.OrderResponse;
import ngtronghao.spring_micro_ecommerce_app.orderservice.model.entity.Order;
import ngtronghao.spring_micro_ecommerce_app.orderservice.model.mapper.OrderMapper;
import ngtronghao.spring_micro_ecommerce_app.orderservice.queue.OrderProducer;
import ngtronghao.spring_micro_ecommerce_app.orderservice.queue.message.OrderCreatedMessage;
import ngtronghao.spring_micro_ecommerce_app.orderservice.repository.OrderRepository;
import ngtronghao.spring_micro_ecommerce_app.orderservice.service.helpers.OrderReferenceGenerate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final UserClient userClient;
    private final ProductClient productClient;
    private final PaymentClient paymentClient;
    private final OrderProducer orderProducer;

    public OrderResponse createOrder(CreateOrderRequest request) {
        try {
            // 1. Validate user
            var user = userClient.getUserById(request.customerId())
                    .orElseThrow(() -> new NotFoundException("Cannot create order: User not found with id " + request.customerId()));

            // 2. Purchase products (this will also validate product availability)
            var items = productClient.purchaseProducts(request.items());

            // 3. Create and save order (omitted actual saving logic for brevity)
            Order order = Order.builder()
                    .reference(OrderReferenceGenerate.generateOrderReference())
                    .customerId(request.customerId())
                    .totalAmount(items.stream()
                            .map(item -> item.price().multiply(BigDecimal.valueOf(item.purchasedQuantity())))
                            .reduce(BigDecimal.ZERO, BigDecimal::add))
                    .orderLineItems(orderMapper.toOrderLineItems(items))
                    .build();

            // 4. Return response (omitted actual response construction for brevity)
            var savedOrder = orderRepository.save(order);

            // 5. Create payment
            paymentClient.createPayment(
                    PaymentRequest.builder()
                            .orderId(savedOrder.getId())
                            .orderReference(savedOrder.getReference())
                            .totalAmount(savedOrder.getTotalAmount())
                            .customer(user)
                            .build(
            ));

            // 6. Produce order created event
            orderProducer.sendOrderCreatedEvent(
                    "order-created-topic",
                    new OrderCreatedMessage(
                            savedOrder.getReference(),
                            savedOrder.getTotalAmount(),
                            user
                    )
            );

            return orderMapper.toOrderResponse(savedOrder);
        } catch (FeignException.NotFound e) {
            throw new NotFoundException("Cannot create order: " + e.getMessage());
        } catch (FeignException.BadRequest e) {
            throw new IllegalArgumentException("Cannot create order: " + e.getMessage());
        }
    }

    public OrderResponse getOrderById(Long orderId) {
        var order = orderRepository.findById(orderId)
                .orElseThrow(() -> new NotFoundException("Order not found with id " + orderId));
        return orderMapper.toOrderResponse(order);
    }
}
