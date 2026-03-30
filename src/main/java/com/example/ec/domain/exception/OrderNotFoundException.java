package com.example.ec.domain.exception;

import com.example.ec.domain.model.OrderId;

/**
 * 注文が見つからない例外
 * ドメイン層 - Spring/JPA に非依存
 */
public class OrderNotFoundException extends RuntimeException {

    public OrderNotFoundException(OrderId orderId) {
        super(String.format("注文が見つかりません: OrderId=%d", orderId.getValue()));
    }
}
