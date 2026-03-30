package com.example.ec.adapter.out.persistence.repository;

import com.example.ec.adapter.out.persistence.entity.OrderJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data JPA Repository for OrderJpaEntity
 *
 * ★ Ports and Adapters のポイント ★
 * - これは Spring JPA の技術的な実装。adapter 層にのみ存在する
 * - アプリケーション層の OrderRepository（Port）とは別インターフェース
 */
public interface OrderJpaRepository extends JpaRepository<OrderJpaEntity, Long> {
}
