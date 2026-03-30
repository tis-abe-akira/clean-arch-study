package com.example.ec.feature.order.domain.exception;

import com.example.ec.feature.order.domain.model.OrderId;

/**
 * 注文が見つからない例外
 * ドメイン層 - Spring/JPA に非依存
 */
public class OrderNotFoundException extends RuntimeException {

    public OrderNotFoundException(OrderId orderId) {
        super(String.format("注文が見つかりません: OrderId=%d", orderId.getValue()));
    }
}
