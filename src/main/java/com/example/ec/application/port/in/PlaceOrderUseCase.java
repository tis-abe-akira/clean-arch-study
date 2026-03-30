package com.example.ec.application.port.in;

import com.example.ec.application.dto.PlaceOrderCommand;
import com.example.ec.domain.model.OrderId;

/**
 * 注文作成 Inbound Port（Use Case インターフェース）
 *
 * ★ Ports and Adapters のポイント ★
 * - このインターフェースはアプリケーション層が定義する「入口」
 * - Web Adapter（RestController）はこのインターフェースにのみ依存する
 * - UseCase実装（OrderService）がこのインターフェースを実装する
 * - 依存方向: adapter.in.web → application.port.in ← application.service
 */
public interface PlaceOrderUseCase {
    /**
     * 注文を作成する
     * @param command 注文作成コマンド
     * @return 生成された注文ID
     */
    OrderId placeOrder(PlaceOrderCommand command);
}
