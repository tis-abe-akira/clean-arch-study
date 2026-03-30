package com.example.ec.feature.order.application.service;

import com.example.ec.feature.order.application.dto.PlaceOrderCommand;
import com.example.ec.feature.order.application.port.in.GetOrderUseCase;
import com.example.ec.feature.order.application.port.in.PlaceOrderUseCase;
import com.example.ec.feature.order.application.port.out.OrderRepository;
import com.example.ec.feature.product.application.port.out.ProductRepository;
import com.example.ec.feature.order.domain.exception.OrderNotFoundException;
import com.example.ec.feature.product.domain.exception.ProductNotFoundException;
import com.example.ec.feature.order.domain.model.*;
import com.example.ec.feature.product.domain.model.Product;
import com.example.ec.feature.product.domain.model.ProductId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

/**
 * 注文ユースケース実装（Application Service）
 *
 * ★ Ports and Adapters のポイント ★
 * - Inbound Port（PlaceOrderUseCase, GetOrderUseCase）を実装する
 * - Outbound Port（OrderRepository, ProductRepository）のインターフェースに依存する
 *   → JPA の実装クラスを直接知らない（依存性逆転の原則 DIP）
 * - ドメインオブジェクトを直接操作して業務ロジックを実行する
 */
@Service
@Transactional
public class OrderService implements PlaceOrderUseCase, GetOrderUseCase {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final AtomicLong idSequence = new AtomicLong(1);

    public OrderService(OrderRepository orderRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    @Override
    public OrderId placeOrder(PlaceOrderCommand command) {
        List<OrderItem> orderItems = command.getItems().stream()
                .map(itemCmd -> {
                    ProductId productId = new ProductId(itemCmd.getProductId());
                    Product product = productRepository.findById(productId)
                            .orElseThrow(() -> new ProductNotFoundException(productId));

                    product.decreaseStock(itemCmd.getQuantity());
                    productRepository.save(product);

                    return new OrderItem(
                            product.getId(),
                            product.getName(),
                            product.getPrice(),
                            itemCmd.getQuantity()
                    );
                })
                .collect(Collectors.toList());

        OrderId orderId = new OrderId(idSequence.getAndIncrement());
        Order order = Order.create(orderId, orderItems);
        Order savedOrder = orderRepository.save(order);

        return savedOrder.getId();
    }

    @Override
    @Transactional(readOnly = true)
    public Order getOrder(OrderId orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));
    }
}
