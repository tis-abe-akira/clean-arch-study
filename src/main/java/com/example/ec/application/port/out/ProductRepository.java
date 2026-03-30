package com.example.ec.application.port.out;

import com.example.ec.domain.model.Product;
import com.example.ec.domain.model.ProductId;

import java.util.List;
import java.util.Optional;

/**
 * 商品永続化 Outbound Port（Repository インターフェース）
 *
 * ★ Ports and Adapters のポイント ★
 * - このインターフェースはアプリケーション層（内側）が定義する「出口」
 * - JPA実装（ProductPersistenceAdapter）はこのインターフェースを実装する
 * - 依存方向: application.service → application.port.out ← adapter.out.persistence
 */
public interface ProductRepository {
    /**
     * 全商品を取得する
     */
    List<Product> findAll();

    /**
     * 商品IDで商品を検索する
     */
    Optional<Product> findById(ProductId productId);

    /**
     * 商品を保存する（在庫更新に使用）
     */
    Product save(Product product);
}
