package com.example.ec.adapter.out.persistence.repository;

import com.example.ec.adapter.out.persistence.entity.ProductJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data JPA Repository for ProductJpaEntity
 *
 * ★ Ports and Adapters のポイント ★
 * - これは Spring JPA の技術的な実装。adapter 層にのみ存在する
 * - アプリケーション層の ProductRepository（Port）とは別インターフェース
 * - ProductPersistenceAdapter がこれを使い、Port を実装する
 */
public interface ProductJpaRepository extends JpaRepository<ProductJpaEntity, Long> {
}
