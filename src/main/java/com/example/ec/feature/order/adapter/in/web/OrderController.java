package com.example.ec.feature.order.adapter.in.web;

import com.example.ec.feature.order.adapter.in.web.dto.PlaceOrderRequest;
import com.example.ec.feature.order.adapter.in.web.dto.OrderResponse;
import com.example.ec.feature.order.application.dto.PlaceOrderCommand;
import com.example.ec.feature.order.application.port.in.GetOrderUseCase;
import com.example.ec.feature.order.application.port.in.PlaceOrderUseCase;
import com.example.ec.feature.order.domain.model.Order;
import com.example.ec.feature.order.domain.model.OrderId;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 注文 REST Controller（Inbound Adapter）
 */
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final PlaceOrderUseCase placeOrderUseCase;
    private final GetOrderUseCase getOrderUseCase;

    public OrderController(PlaceOrderUseCase placeOrderUseCase, GetOrderUseCase getOrderUseCase) {
        this.placeOrderUseCase = placeOrderUseCase;
        this.getOrderUseCase = getOrderUseCase;
    }

    @PostMapping
    public ResponseEntity<OrderResponse> placeOrder(@RequestBody PlaceOrderRequest request) {
        PlaceOrderCommand command = toCommand(request);
        OrderId orderId = placeOrderUseCase.placeOrder(command);
        Order order = getOrderUseCase.getOrder(orderId);
        return ResponseEntity
                .created(URI.create("/api/orders/" + orderId.getValue()))
                .body(OrderResponse.from(order));
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<OrderResponse> getOrder(@PathVariable Long orderId) {
        Order order = getOrderUseCase.getOrder(new OrderId(orderId));
        return ResponseEntity.ok(OrderResponse.from(order));
    }

    private PlaceOrderCommand toCommand(PlaceOrderRequest request) {
        List<PlaceOrderCommand.OrderItemCommand> itemCommands = request.getItems().stream()
                .map(item -> new PlaceOrderCommand.OrderItemCommand(
                        item.getProductId(),
                        item.getQuantity()
                ))
                .collect(Collectors.toList());
        return new PlaceOrderCommand(itemCommands);
    }
}
