package com.example.ec.adapter.out.persistence.mapper;

import com.example.ec.adapter.out.persistence.entity.OrderItemJpaEntity;
import com.example.ec.adapter.out.persistence.entity.OrderJpaEntity;
import com.example.ec.domain.model.*;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 注文 JPA Entity ↔ ドメインモデル 変換マッパー
 *
 * ★ Ports and Adapters のポイント ★
 * - このマッパーは adapter 層にのみ存在する
 * - ドメインモデル（Order）は JPA Entity を知らない（依存なし）
 */
@Component
public class OrderMapper {

    /**
     * JPA Entity → ドメインモデル
     */
    public Order toDomain(OrderJpaEntity entity) {
        List<OrderItem> items = entity.getItems().stream()
                .map(this::toOrderItemDomain)
                .collect(Collectors.toList());

        return new Order(
                new OrderId(entity.getId()),
                items,
                OrderStatus.valueOf(entity.getStatus()),
                entity.getOrderedAt()
        );
    }

    private OrderItem toOrderItemDomain(OrderItemJpaEntity itemEntity) {
        return new OrderItem(
                new ProductId(itemEntity.getProductId()),
                itemEntity.getProductName(),
                Money.of(BigDecimal.valueOf(itemEntity.getUnitPriceAmount())),
                itemEntity.getQuantity()
        );
    }

    /**
     * ドメインモデル → JPA Entity
     */
    public OrderJpaEntity toJpaEntity(Order domain) {
        OrderJpaEntity orderEntity = new OrderJpaEntity();
        orderEntity.setId(domain.getId().getValue());
        orderEntity.setStatus(domain.getStatus().name());
        orderEntity.setOrderedAt(domain.getOrderedAt());

        List<OrderItemJpaEntity> itemEntities = domain.getItems().stream()
                .map(item -> toOrderItemJpaEntity(item, orderEntity))
                .collect(Collectors.toList());
        orderEntity.setItems(itemEntities);

        return orderEntity;
    }

    private OrderItemJpaEntity toOrderItemJpaEntity(OrderItem item, OrderJpaEntity orderEntity) {
        OrderItemJpaEntity itemEntity = new OrderItemJpaEntity();
        itemEntity.setOrder(orderEntity);
        itemEntity.setProductId(item.getProductId().getValue());
        itemEntity.setProductName(item.getProductName());
        itemEntity.setUnitPriceAmount(item.getUnitPrice().getAmount().longValue());
        itemEntity.setQuantity(item.getQuantity());
        return itemEntity;
    }
}
