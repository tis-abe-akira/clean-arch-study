package com.example.ec.adapter.in.web;

import com.example.ec.adapter.in.web.dto.PlaceOrderRequest;
import com.example.ec.adapter.in.web.dto.OrderResponse;
import com.example.ec.application.dto.PlaceOrderCommand;
import com.example.ec.application.port.in.GetOrderUseCase;
import com.example.ec.application.port.in.PlaceOrderUseCase;
import com.example.ec.domain.model.Order;
import com.example.ec.domain.model.OrderId;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 注文 REST Controller（Inbound Adapter）
 *
 * ★ Ports and Adapters のポイント ★
 * - このクラスは Inbound Adapter として HTTP リクエストを受け付ける
 * - Inbound Port（PlaceOrderUseCase, GetOrderUseCase）にのみ依存する
 * - Application Service や JPA を直接知らない
 * - Web層DTO ↔ Application層CommandDTO の変換もここで行う
 *
 * 依存方向: OrderController → [PlaceOrderUseCase interface] ← OrderService
 */
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    // Inbound Port（インターフェース）に依存。実装クラス（OrderService）には依存しない
    private final PlaceOrderUseCase placeOrderUseCase;
    private final GetOrderUseCase getOrderUseCase;

    public OrderController(PlaceOrderUseCase placeOrderUseCase, GetOrderUseCase getOrderUseCase) {
        this.placeOrderUseCase = placeOrderUseCase;
        this.getOrderUseCase = getOrderUseCase;
    }

    /**
     * 注文作成 POST /api/orders
     */
    @PostMapping
    public ResponseEntity<OrderResponse> placeOrder(@RequestBody PlaceOrderRequest request) {
        // Web層のリクエストDTOをアプリケーション層のコマンドに変換
        PlaceOrderCommand command = toCommand(request);

        // Inbound Port（Use Case）を呼ぶ
        OrderId orderId = placeOrderUseCase.placeOrder(command);

        // 作成した注文を取得してレスポンスとして返す
        Order order = getOrderUseCase.getOrder(orderId);
        return ResponseEntity
                .created(URI.create("/api/orders/" + orderId.getValue()))
                .body(OrderResponse.from(order));
    }

    /**
     * 注文取得 GET /api/orders/{orderId}
     */
    @GetMapping("/{orderId}")
    public ResponseEntity<OrderResponse> getOrder(@PathVariable Long orderId) {
        Order order = getOrderUseCase.getOrder(new OrderId(orderId));
        return ResponseEntity.ok(OrderResponse.from(order));
    }

    // Web層DTO → Application層Command 変換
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
