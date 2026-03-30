package com.example.ec.adapter.in.web.dto;

import com.example.ec.domain.model.Order;
import com.example.ec.domain.model.OrderItem;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 注文レスポンス DTO（Web層専用）
 *
 * ★ Ports and Adapters のポイント ★
 * - ドメインモデル（Order）を直接外部に公開しない
 * - Web層のDTOに変換することで、ドメインモデルの変更がAPIに影響しない
 */
public class OrderResponse {
    private final Long orderId;
    private final String status;
    private final BigDecimal totalAmount;
    private final LocalDateTime orderedAt;
    private final List<OrderItemResponse> items;

    private OrderResponse(Long orderId, String status, BigDecimal totalAmount,
                          LocalDateTime orderedAt, List<OrderItemResponse> items) {
        this.orderId = orderId;
        this.status = status;
        this.totalAmount = totalAmount;
        this.orderedAt = orderedAt;
        this.items = items;
    }

    /** ドメインモデルからレスポンスDTOを生成するファクトリメソッド */
    public static OrderResponse from(Order order) {
        List<OrderItemResponse> itemResponses = order.getItems().stream()
                .map(OrderItemResponse::from)
                .collect(Collectors.toList());

        return new OrderResponse(
                order.getId().getValue(),
                order.getStatus().name(),
                order.totalAmount().getAmount(),
                order.getOrderedAt(),
                itemResponses
        );
    }

    public Long getOrderId() { return orderId; }
    public String getStatus() { return status; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public LocalDateTime getOrderedAt() { return orderedAt; }
    public List<OrderItemResponse> getItems() { return items; }

    public static class OrderItemResponse {
        private final Long productId;
        private final String productName;
        private final BigDecimal unitPrice;
        private final int quantity;
        private final BigDecimal subtotal;

        private OrderItemResponse(Long productId, String productName, BigDecimal unitPrice,
                                  int quantity, BigDecimal subtotal) {
            this.productId = productId;
            this.productName = productName;
            this.unitPrice = unitPrice;
            this.quantity = quantity;
            this.subtotal = subtotal;
        }

        public static OrderItemResponse from(OrderItem item) {
            return new OrderItemResponse(
                    item.getProductId().getValue(),
                    item.getProductName(),
                    item.getUnitPrice().getAmount(),
                    item.getQuantity(),
                    item.subtotal().getAmount()
            );
        }

        public Long getProductId() { return productId; }
        public String getProductName() { return productName; }
        public BigDecimal getUnitPrice() { return unitPrice; }
        public int getQuantity() { return quantity; }
        public BigDecimal getSubtotal() { return subtotal; }
    }
}
