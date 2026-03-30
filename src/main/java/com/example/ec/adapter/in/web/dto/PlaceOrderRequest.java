package com.example.ec.adapter.in.web.dto;

import java.util.List;

/**
 * 注文作成リクエスト DTO（Web層専用）
 *
 * ★ Ports and Adapters のポイント ★
 * - Web層専用の DTO。ドメインモデルとは分離されている
 * - Controller はこれを受け取り、Application層のCommandに変換してUse Caseを呼ぶ
 */
public class PlaceOrderRequest {
    private List<OrderItemRequest> items;

    public PlaceOrderRequest() {}

    public List<OrderItemRequest> getItems() { return items; }
    public void setItems(List<OrderItemRequest> items) { this.items = items; }

    public static class OrderItemRequest {
        private Long productId;
        private int quantity;

        public OrderItemRequest() {}

        public Long getProductId() { return productId; }
        public void setProductId(Long productId) { this.productId = productId; }
        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
    }
}
