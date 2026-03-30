package com.example.ec.feature.product.domain.exception;

import com.example.ec.feature.product.domain.model.ProductId;

/**
 * 在庫不足例外
 * ドメイン層 - Spring/JPA に非依存
 */
public class InsufficientStockException extends RuntimeException {
    private final ProductId productId;
    private final String productName;
    private final int currentStock;
    private final int requestedQuantity;

    public InsufficientStockException(
            ProductId productId,
            String productName,
            int currentStock,
            int requestedQuantity) {
        super(String.format(
            "在庫不足: 商品「%s」(ID=%d) の在庫が不足しています。現在の在庫: %d, 要求数量: %d",
            productName, productId.getValue(), currentStock, requestedQuantity
        ));
        this.productId = productId;
        this.productName = productName;
        this.currentStock = currentStock;
        this.requestedQuantity = requestedQuantity;
    }

    public ProductId getProductId() { return productId; }
    public String getProductName() { return productName; }
    public int getCurrentStock() { return currentStock; }
    public int getRequestedQuantity() { return requestedQuantity; }
}
