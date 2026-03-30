package com.example.ec.adapter.out.persistence;

import com.example.ec.adapter.out.persistence.mapper.ProductMapper;
import com.example.ec.adapter.out.persistence.repository.ProductJpaRepository;
import com.example.ec.application.port.out.ProductRepository;
import com.example.ec.domain.model.Product;
import com.example.ec.domain.model.ProductId;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 商品永続化アダプター（Outbound Adapter）
 *
 * ★ Ports and Adapters のポイント ★
 * - Outbound Port（ProductRepository）を実装することで、
 *   DIP（依存性逆転の原則）が実現される
 * - アプリケーション層（内側）は「ProductRepository というPortに向かって依存」
 * - このクラス（外側）は「ProductRepository というPortを実装することで内側を向く」
 * - 結果: アプリケーション層は JPA を一切知らない
 *
 * 依存方向:
 *   application.service → [ProductRepository interface] ← ProductPersistenceAdapter（このクラス）
 */
@Component
public class ProductPersistenceAdapter implements ProductRepository {

    private final ProductJpaRepository jpaRepository;
    private final ProductMapper mapper;

    public ProductPersistenceAdapter(ProductJpaRepository jpaRepository, ProductMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public List<Product> findAll() {
        return jpaRepository.findAll()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Product> findById(ProductId productId) {
        return jpaRepository.findById(productId.getValue())
                .map(mapper::toDomain);
    }

    @Override
    public Product save(Product product) {
        var entity = mapper.toJpaEntity(product);
        var savedEntity = jpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }
}
