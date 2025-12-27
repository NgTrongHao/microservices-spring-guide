package ngtronghao.spring_micro_ecommerce_app.orderservice.model.mapper;

import ngtronghao.spring_micro_ecommerce_app.orderservice.api.dto.PurchaseProductResponse;
import ngtronghao.spring_micro_ecommerce_app.orderservice.model.dto.OrderLineItemResponse;
import ngtronghao.spring_micro_ecommerce_app.orderservice.model.dto.OrderResponse;
import ngtronghao.spring_micro_ecommerce_app.orderservice.model.entity.Order;
import ngtronghao.spring_micro_ecommerce_app.orderservice.model.entity.OrderLineItem;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderMapper {
    public List<OrderLineItem> toOrderLineItems(List<PurchaseProductResponse> items) {
        return items.stream()
                .map(item -> OrderLineItem.builder()
                        .productId(item.productId())
                        .quantity(item.purchasedQuantity())
                        .price(item.price())
                        .build())
                .toList();
    }

    public OrderResponse toOrderResponse(Order order) {
        return OrderResponse.builder()
                .orderId(order.getId())
                .reference(order.getReference())
                .customerId(order.getCustomerId())
                .totalAmount(order.getTotalAmount())
                .orderLineItems(order.getOrderLineItems().stream()
                        .map(lineItem -> OrderLineItemResponse.builder()
                                .productId(lineItem.getProductId())
                                .price(lineItem.getPrice())
                                .quantity(lineItem.getQuantity())
                                .build())
                        .toList())
                .build();
    }
}
