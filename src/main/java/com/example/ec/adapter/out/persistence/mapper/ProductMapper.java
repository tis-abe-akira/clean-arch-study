package com.example.ec.adapter.out.persistence.mapper;

import com.example.ec.adapter.out.persistence.entity.ProductJpaEntity;
import com.example.ec.domain.model.Money;
import com.example.ec.domain.model.Product;
import com.example.ec.domain.model.ProductId;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * 商品 JPA Entity ↔ ドメインモデル 変換マッパー
 *
 * ★ Ports and Adapters のポイント ★
 * - このマッパーは adapter 層にのみ存在する
 * - ドメインモデル（Product）は JPA Entity を知らない
 * - JPA Entity（ProductJpaEntity）はドメインモデルを知らない
 * - このマッパーが両者の橋渡しをする（Anti-Corruption Layer の役割）
 */
@Component
public class ProductMapper {

    /**
     * JPA Entity → ドメインモデル
     */
    public Product toDomain(ProductJpaEntity entity) {
        return new Product(
                new ProductId(entity.getId()),
                entity.getName(),
                entity.getDescription(),
                Money.of(BigDecimal.valueOf(entity.getPriceAmount())),
                entity.getStockQuantity()
        );
    }

    /**
     * ドメインモデル → JPA Entity
     */
    public ProductJpaEntity toJpaEntity(Product domain) {
        ProductJpaEntity entity = new ProductJpaEntity();
        // IDがある場合は設定（更新時）
        if (domain.getId() != null) {
            entity.setId(domain.getId().getValue());
        }
        entity.setName(domain.getName());
        entity.setDescription(domain.getDescription());
        entity.setPriceAmount(domain.getPrice().getAmount().longValue());
        entity.setStockQuantity(domain.getStockQuantity());
        return entity;
    }
}
