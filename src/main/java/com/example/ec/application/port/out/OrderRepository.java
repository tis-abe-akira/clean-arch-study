package com.example.ec.application.port.out;

import com.example.ec.domain.model.Order;
import com.example.ec.domain.model.OrderId;

import java.util.Optional;

/**
 * 注文永続化 Outbound Port（Repository インターフェース）
 *
 * ★ Ports and Adapters のポイント ★
 * - このインターフェースはアプリケーション層（内側）が定義する「出口」
 * - JPA実装（OrderPersistenceAdapter）はこのインターフェースを実装する
 * - アプリケーション層はこのインターフェースにのみ依存し、JPAを知らない
 * - 依存方向: application.service → application.port.out ← adapter.out.persistence
 *   ↑ この逆転（依存性逆転の原則 DIP）がClean Architectureの核心
 */
public interface OrderRepository {
    /**
     * 注文を保存する
     */
    Order save(Order order);

    /**
     * 注文IDで注文を検索する
     */
    Optional<Order> findById(OrderId orderId);
}
