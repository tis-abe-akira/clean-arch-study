package com.example.ec.application.port.in;

import com.example.ec.domain.model.Order;
import com.example.ec.domain.model.OrderId;

/**
 * 注文取得 Inbound Port（Use Case インターフェース）
 *
 * ★ Ports and Adapters のポイント ★
 * - このインターフェースはアプリケーション層が定義する「入口」
 * - 依存方向: adapter.in.web → application.port.in ← application.service
 */
public interface GetOrderUseCase {
    /**
     * 注文IDで注文を取得する
     * @param orderId 注文ID
     * @return 注文
     */
    Order getOrder(OrderId orderId);
}
