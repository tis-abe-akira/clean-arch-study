package com.example.ec.feature.order.domain.model;

import com.example.ec.core.domain.model.Money;
import com.example.ec.feature.product.domain.model.ProductId;

import java.util.Objects;

/**
 * 注文明細（Entity）
 * ドメイン層 - Spring/JPA に非依存
 */
public class OrderItem {
    private final ProductId productId;
    private final String productName;
    private final Money unitPrice;
    private final int quantity;

    public OrderItem(ProductId productId, String productName, Money unitPrice, int quantity) {
        Objects.requireNonNull(productId, "productId cannot be null");
        Objects.requireNonNull(productName, "productName cannot be null");
        Objects.requireNonNull(unitPrice, "unitPrice cannot be null");
        if (quantity <= 0) {
            throw new IllegalArgumentException("quantity must be positive: " + quantity);
        }
        this.productId = productId;
        this.productName = productName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    /**
     * 明細の小計を計算する（ドメインビジネスロジック）
     */
    public Money subtotal() {
        return unitPrice.multiply(quantity);
    }

    // Getters
    public ProductId getProductId() { return productId; }
    public String getProductName() { return productName; }
    public Money getUnitPrice() { return unitPrice; }
    public int getQuantity() { return quantity; }
}
