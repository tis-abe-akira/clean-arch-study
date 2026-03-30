package com.example.ec.feature.product.adapter.out.persistence.mapper;

import com.example.ec.feature.product.adapter.out.persistence.entity.ProductJpaEntity;
import com.example.ec.core.domain.model.Money;
import com.example.ec.feature.product.domain.model.Product;
import com.example.ec.feature.product.domain.model.ProductId;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * 商品 JPA Entity ↔ ドメインモデル 変換マッパー
 */
@Component
public class ProductMapper {

    public Product toDomain(ProductJpaEntity entity) {
        return new Product(
                new ProductId(entity.getId()),
                entity.getName(),
                entity.getDescription(),
                Money.of(BigDecimal.valueOf(entity.getPriceAmount())),
                entity.getStockQuantity()
        );
    }

    public ProductJpaEntity toJpaEntity(Product domain) {
        ProductJpaEntity entity = new ProductJpaEntity();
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
