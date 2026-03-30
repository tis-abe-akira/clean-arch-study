package com.example.ec.adapter.out.persistence;

import com.example.ec.adapter.out.persistence.mapper.OrderMapper;
import com.example.ec.adapter.out.persistence.repository.OrderJpaRepository;
import com.example.ec.application.port.out.OrderRepository;
import com.example.ec.domain.model.Order;
import com.example.ec.domain.model.OrderId;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * 注文永続化アダプター（Outbound Adapter）
 *
 * ★ Ports and Adapters のポイント ★
 * - Outbound Port（OrderRepository）を実装する
 * - アプリケーション層は JPA を一切知らない
 * - Spring の @Transactional はアプリケーション層の @Service に委任
 */
@Component
public class OrderPersistenceAdapter implements OrderRepository {

    private final OrderJpaRepository jpaRepository;
    private final OrderMapper mapper;

    public OrderPersistenceAdapter(OrderJpaRepository jpaRepository, OrderMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Order save(Order order) {
        var entity = mapper.toJpaEntity(order);
        var savedEntity = jpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Order> findById(OrderId orderId) {
        return jpaRepository.findById(orderId.getValue())
                .map(mapper::toDomain);
    }
}
