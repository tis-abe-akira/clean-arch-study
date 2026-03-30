package com.example.ec.application.dto;

import java.util.List;

/**
 * 注文作成コマンド（Application層 DTO）
 *
 * Use Case の引数として使用される。
 * Web層(Controller)はこのオブジェクトを生成してUse Caseに渡す。
 */
public class PlaceOrderCommand {
    private final List<OrderItemCommand> items;

    public PlaceOrderCommand(List<OrderItemCommand> items) {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("注文明細が空です");
        }
        this.items = List.copyOf(items);
    }

    public List<OrderItemCommand> getItems() {
        return items;
    }

    /**
     * 注文明細コマンド
     */
    public static class OrderItemCommand {
        private final Long productId;
        private final int quantity;

        public OrderItemCommand(Long productId, int quantity) {
            this.productId = productId;
            this.quantity = quantity;
        }

        public Long getProductId() { return productId; }
        public int getQuantity() { return quantity; }
    }
}
