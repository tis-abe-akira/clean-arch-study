package com.example.ec.application.port.in;

import com.example.ec.domain.model.Product;
import com.example.ec.domain.model.ProductId;

import java.util.List;

/**
 * 商品取得 Inbound Port（Use Case インターフェース）
 *
 * ★ Ports and Adapters のポイント ★
 * - このインターフェースはアプリケーション層が定義する「入口」
 * - 依存方向: adapter.in.web → application.port.in ← application.service
 */
public interface GetProductUseCase {
    /**
     * 全商品を取得する
     */
    List<Product> getAllProducts();

    /**
     * 商品IDで商品を取得する
     */
    Product getProduct(ProductId productId);
}
