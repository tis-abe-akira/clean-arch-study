package com.example.ec.feature.order.adapter.out.persistence;

import com.example.ec.feature.order.adapter.out.persistence.mapper.OrderMapper;
import com.example.ec.feature.order.adapter.out.persistence.repository.OrderJpaRepository;
import com.example.ec.feature.order.application.port.out.OrderRepository;
import com.example.ec.feature.order.domain.model.Order;
import com.example.ec.feature.order.domain.model.OrderId;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * 注文永続化アダプター（Outbound Adapter）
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
