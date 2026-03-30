package com.example.ec.feature.order.application.port.out;

import com.example.ec.feature.order.domain.model.Order;
import com.example.ec.feature.order.domain.model.OrderId;

import java.util.Optional;

/**
 * 注文永続化 Outbound Port（Repository インターフェース）
 */
public interface OrderRepository {
    Order save(Order order);
    Optional<Order> findById(OrderId orderId);
}
