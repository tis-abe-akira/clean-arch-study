package com.example.ec.feature.order.domain.model;

import com.example.ec.core.domain.model.Money;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * 注文（Aggregate Root）
 * ドメイン層 - Spring/JPA に非依存
 */
public class Order {
    private final OrderId id;
    private final List<OrderItem> items;
    private OrderStatus status;
    private final LocalDateTime orderedAt;

    /** 新規注文生成用ファクトリメソッド */
    public static Order create(OrderId id, List<OrderItem> items) {
        Objects.requireNonNull(id, "id cannot be null");
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Order must have at least one item");
        }
        return new Order(id, new ArrayList<>(items), OrderStatus.PENDING, LocalDateTime.now());
    }

    /** 永続化データからの再構築用コンストラクタ */
    public Order(OrderId id, List<OrderItem> items, OrderStatus status, LocalDateTime orderedAt) {
        this.id = Objects.requireNonNull(id, "id cannot be null");
        this.items = new ArrayList<>(Objects.requireNonNull(items, "items cannot be null"));
        this.status = Objects.requireNonNull(status, "status cannot be null");
        this.orderedAt = Objects.requireNonNull(orderedAt, "orderedAt cannot be null");
    }

    /**
     * 注文合計金額を計算する（ドメインビジネスロジック）
     */
    public Money totalAmount() {
        return items.stream()
                .map(OrderItem::subtotal)
                .reduce(Money.of(0), Money::add);
    }

    /**
     * 注文を確定する（ドメインビジネスロジック）
     */
    public void confirm() {
        if (this.status != OrderStatus.PENDING) {
            throw new IllegalStateException(
                "注文を確定できません。現在のステータス: " + this.status
            );
        }
        this.status = OrderStatus.CONFIRMED;
    }

    /**
     * 注文をキャンセルする（ドメインビジネスロジック）
     */
    public void cancel() {
        if (this.status == OrderStatus.SHIPPED) {
            throw new IllegalStateException("発送済みの注文はキャンセルできません");
        }
        this.status = OrderStatus.CANCELLED;
    }

    // Getters
    public OrderId getId() { return id; }
    public List<OrderItem> getItems() { return Collections.unmodifiableList(items); }
    public OrderStatus getStatus() { return status; }
    public LocalDateTime getOrderedAt() { return orderedAt; }
}
