package com.example.ec.feature.product.domain.exception;

import com.example.ec.feature.product.domain.model.ProductId;

/**
 * 商品が見つからない例外
 * ドメイン層 - Spring/JPA に非依存
 */
public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(ProductId productId) {
        super(String.format("商品が見つかりません: ProductId=%d", productId.getValue()));
    }
}
