package com.example.ec.feature.order.adapter.out.persistence.repository;

import com.example.ec.feature.order.adapter.out.persistence.entity.OrderJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data JPA Repository for OrderJpaEntity
 */
public interface OrderJpaRepository extends JpaRepository<OrderJpaEntity, Long> {
}
