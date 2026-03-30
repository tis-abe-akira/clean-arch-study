package com.example.ec.feature.order.application.port.in;

import com.example.ec.feature.order.domain.model.Order;
import com.example.ec.feature.order.domain.model.OrderId;

/**
 * 注文取得 Inbound Port（Use Case インターフェース）
 */
public interface GetOrderUseCase {
    Order getOrder(OrderId orderId);
}
