package com.example.ec.feature.product.adapter.out.persistence;

import com.example.ec.feature.product.adapter.out.persistence.mapper.ProductMapper;
import com.example.ec.feature.product.adapter.out.persistence.repository.ProductJpaRepository;
import com.example.ec.feature.product.application.port.out.ProductRepository;
import com.example.ec.feature.product.domain.model.Product;
import com.example.ec.feature.product.domain.model.ProductId;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 商品永続化アダプター（Outbound Adapter）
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
