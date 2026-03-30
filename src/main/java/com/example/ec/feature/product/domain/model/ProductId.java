package com.example.ec.feature.product.domain.model;

import java.util.Objects;

/**
 * 商品ID（Value Object）
 * ドメイン層 - Spring/JPA に非依存
 */
public class ProductId {
    private final Long value;

    public ProductId(Long value) {
        Objects.requireNonNull(value, "ProductId cannot be null");
        this.value = value;
    }

    public Long getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ProductId that = (ProductId) o;
        return Objects.equals(value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return "ProductId(" + value + ")";
    }
}
