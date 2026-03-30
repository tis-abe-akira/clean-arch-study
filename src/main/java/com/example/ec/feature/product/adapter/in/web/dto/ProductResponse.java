package com.example.ec.feature.product.adapter.in.web.dto;

import com.example.ec.feature.product.domain.model.Product;

import java.math.BigDecimal;

/**
 * 商品レスポンス DTO（Web層専用）
 */
public class ProductResponse {
    private final Long productId;
    private final String name;
    private final String description;
    private final BigDecimal price;
    private final int stockQuantity;

    private ProductResponse(Long productId, String name, String description,
                            BigDecimal price, int stockQuantity) {
        this.productId = productId;
        this.name = name;
        this.description = description;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    public static ProductResponse from(Product product) {
        return new ProductResponse(
                product.getId().getValue(),
                product.getName(),
                product.getDescription(),
                product.getPrice().getAmount(),
                product.getStockQuantity()
        );
    }

    public Long getProductId() { return productId; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public BigDecimal getPrice() { return price; }
    public int getStockQuantity() { return stockQuantity; }
}
