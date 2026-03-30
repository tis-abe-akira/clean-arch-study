package com.example.ec.application.service;

import com.example.ec.application.dto.PlaceOrderCommand;
import com.example.ec.application.port.in.GetOrderUseCase;
import com.example.ec.application.port.in.PlaceOrderUseCase;
import com.example.ec.application.port.out.OrderRepository;
import com.example.ec.application.port.out.ProductRepository;
import com.example.ec.domain.exception.OrderNotFoundException;
import com.example.ec.domain.exception.ProductNotFoundException;
import com.example.ec.domain.model.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

/**
 * 注文ユースケース実装（Application Service）
 *
 * ★ Ports and Adapters のポイント ★
 * - Inbound Port（PlaceOrderUseCase, GetOrderUseCase）を実装する
 * - Outbound Port（OrderRepository, ProductRepository）のインターフェースに依存する
 *   → JPA の実装クラスを直接知らない（依存性逆転の原則 DIP）
 * - ドメインオブジェクトを直接操作して業務ロジックを実行する
 *
 * 依存方向:
 *   adapter.in.web → [PlaceOrderUseCase] ← OrderService → [OrderRepository] ← adapter.out.persistence
 */
@Service
@Transactional
public class OrderService implements PlaceOrderUseCase, GetOrderUseCase {

    // Outbound Port（インターフェース）に依存。JPA実装クラスには依存しない
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    // デモ用の簡易IDジェネレーター（本番ではDBシーケンスを使うべき）
    private final AtomicLong idSequence = new AtomicLong(1);

    public OrderService(OrderRepository orderRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    /**
     * 注文を作成する（Inbound Port実装）
     *
     * ビジネスロジック:
     * 1. 各商品の在庫確認
     * 2. 在庫を減らす（ドメインロジック呼び出し）
     * 3. 注文明細を構築
     * 4. 注文エンティティを生成
     * 5. 注文・在庫を永続化
     */
    @Override
    public OrderId placeOrder(PlaceOrderCommand command) {
        // 注文明細を構築（商品の取得と在庫確認）
        List<OrderItem> orderItems = command.getItems().stream()
                .map(itemCmd -> {
                    ProductId productId = new ProductId(itemCmd.getProductId());
                    Product product = productRepository.findById(productId)
                            .orElseThrow(() -> new ProductNotFoundException(productId));

                    // ドメインロジック: 在庫を減らす（在庫不足なら InsufficientStockException）
                    product.decreaseStock(itemCmd.getQuantity());

                    // 在庫更新を永続化
                    productRepository.save(product);

                    return new OrderItem(
                            product.getId(),
                            product.getName(),
                            product.getPrice(),
                            itemCmd.getQuantity()
                    );
                })
                .collect(Collectors.toList());

        // 注文エンティティ生成（ドメインファクトリメソッド使用）
        OrderId orderId = new OrderId(idSequence.getAndIncrement());
        Order order = Order.create(orderId, orderItems);

        // Outbound Port経由で永続化（JPA実装を直接呼ばない）
        Order savedOrder = orderRepository.save(order);

        return savedOrder.getId();
    }

    /**
     * 注文を取得する（Inbound Port実装）
     */
    @Override
    @Transactional(readOnly = true)
    public Order getOrder(OrderId orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));
    }
}
