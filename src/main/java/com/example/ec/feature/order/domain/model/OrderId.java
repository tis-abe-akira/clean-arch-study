package com.example.ec.feature.order.domain.model;

import java.util.Objects;

/**
 * 注文ID（Value Object）
 * ドメイン層 - Spring/JPA に非依存
 */
public class OrderId {
    private final Long value;

    public OrderId(Long value) {
        Objects.requireNonNull(value, "OrderId cannot be null");
        this.value = value;
    }

    public Long getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        OrderId that = (OrderId) o;
        return Objects.equals(value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return "OrderId(" + value + ")";
    }
}
