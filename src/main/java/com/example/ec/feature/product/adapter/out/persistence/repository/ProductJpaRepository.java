package com.example.ec.feature.product.adapter.out.persistence.repository;

import com.example.ec.feature.product.adapter.out.persistence.entity.ProductJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data JPA Repository for ProductJpaEntity
 */
public interface ProductJpaRepository extends JpaRepository<ProductJpaEntity, Long> {
}
