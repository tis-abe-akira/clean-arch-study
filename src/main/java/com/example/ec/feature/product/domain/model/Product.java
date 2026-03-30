package com.example.ec.feature.product.domain.model;

import com.example.ec.core.domain.model.Money;
import com.example.ec.feature.product.domain.exception.InsufficientStockException;

import java.util.Objects;

/**
 * 商品（Aggregate Root）
 * ドメイン層 - Spring/JPA に非依存
 * @Entity は付けない。JPA用クラスは adapter 層に別途存在する
 */
public class Product {
    private final ProductId id;
    private String name;
    private String description;
    private Money price;
    private int stockQuantity;

    public Product(ProductId id, String name, String description, Money price, int stockQuantity) {
        Objects.requireNonNull(id, "id cannot be null");
        Objects.requireNonNull(name, "name cannot be null");
        Objects.requireNonNull(price, "price cannot be null");
        if (stockQuantity < 0) {
            throw new IllegalArgumentException("stockQuantity cannot be negative");
        }
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    /**
     * 在庫を減らす（ドメインビジネスロジック）
     */
    public void decreaseStock(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("quantity must be positive: " + quantity);
        }
        if (this.stockQuantity < quantity) {
            throw new InsufficientStockException(
                this.id, this.name, this.stockQuantity, quantity
            );
        }
        this.stockQuantity -= quantity;
    }

    public boolean hasEnoughStock(int quantity) {
        return this.stockQuantity >= quantity;
    }

    // Getters
    public ProductId getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public Money getPrice() { return price; }
    public int getStockQuantity() { return stockQuantity; }
}
