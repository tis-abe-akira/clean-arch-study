package com.example.ec.feature.product.application.port.in;

import com.example.ec.feature.product.domain.model.Product;
import com.example.ec.feature.product.domain.model.ProductId;

import java.util.List;

/**
 * 商品取得 Inbound Port（Use Case インターフェース）
 */
public interface GetProductUseCase {
    List<Product> getAllProducts();
    Product getProduct(ProductId productId);
}
