package com.example.ec.feature.order.application.port.in;

import com.example.ec.feature.order.application.dto.PlaceOrderCommand;
import com.example.ec.feature.order.domain.model.OrderId;

/**
 * 注文作成 Inbound Port（Use Case インターフェース）
 */
public interface PlaceOrderUseCase {
    OrderId placeOrder(PlaceOrderCommand command);
}
