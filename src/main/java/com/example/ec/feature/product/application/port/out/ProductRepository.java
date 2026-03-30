package com.example.ec.feature.product.application.port.out;

import com.example.ec.feature.product.domain.model.Product;
import com.example.ec.feature.product.domain.model.ProductId;

import java.util.List;
import java.util.Optional;

/**
 * 商品永続化 Outbound Port（Repository インターフェース）
 */
public interface ProductRepository {
    List<Product> findAll();
    Optional<Product> findById(ProductId productId);
    Product save(Product product);
}
