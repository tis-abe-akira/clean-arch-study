package com.example.ec.feature.order.application.service;

import com.example.ec.feature.order.application.dto.PlaceOrderCommand;
import com.example.ec.feature.order.application.port.out.OrderRepository;
import com.example.ec.feature.product.application.port.out.ProductRepository;
import com.example.ec.feature.product.domain.exception.InsufficientStockException;
import com.example.ec.feature.product.domain.exception.ProductNotFoundException;
import com.example.ec.core.domain.model.Money;
import com.example.ec.feature.order.domain.model.*;
import com.example.ec.feature.product.domain.model.Product;
import com.example.ec.feature.product.domain.model.ProductId;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * OrderService ユニットテスト
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("OrderService - 注文ユースケーステスト")
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private OrderService orderService;

    private Product sampleProduct;

    @BeforeEach
    void setUp() {
        sampleProduct = new Product(
                new ProductId(1L),
                "MacBook Pro",
                "高性能ノートPC",
                Money.of(248000L),
                5  // 在庫 5個
        );
    }

    @Test
    @DisplayName("正常な注文作成 - 在庫が十分な場合")
    void placeOrder_success() {
        // Arrange
        when(productRepository.findById(new ProductId(1L)))
                .thenReturn(Optional.of(sampleProduct));
        when(productRepository.save(any(Product.class)))
                .thenAnswer(inv -> inv.getArgument(0));
        when(orderRepository.save(any(Order.class)))
                .thenAnswer(inv -> inv.getArgument(0));

        PlaceOrderCommand command = new PlaceOrderCommand(List.of(
                new PlaceOrderCommand.OrderItemCommand(1L, 2)
        ));

        // Act
        OrderId orderId = orderService.placeOrder(command);

        // Assert
        assertThat(orderId).isNotNull();
        verify(productRepository, times(1)).save(any(Product.class));
        verify(orderRepository, times(1)).save(any(Order.class));
    }

    @Test
    @DisplayName("注文作成失敗 - 在庫不足")
    void placeOrder_insufficientStock() {
        // Arrange
        Product lowStockProduct = new Product(
                new ProductId(1L), "MacBook Pro", "説明", Money.of(248000L), 1
        );
        when(productRepository.findById(new ProductId(1L)))
                .thenReturn(Optional.of(lowStockProduct));

        PlaceOrderCommand command = new PlaceOrderCommand(List.of(
                new PlaceOrderCommand.OrderItemCommand(1L, 3)
        ));

        // Act & Assert
        assertThatThrownBy(() -> orderService.placeOrder(command))
                .isInstanceOf(InsufficientStockException.class)
                .hasMessageContaining("在庫不足");

        verify(orderRepository, never()).save(any(Order.class));
    }

    @Test
    @DisplayName("注文作成失敗 - 存在しない商品ID")
    void placeOrder_productNotFound() {
        // Arrange
        when(productRepository.findById(new ProductId(999L)))
                .thenReturn(Optional.empty());

        PlaceOrderCommand command = new PlaceOrderCommand(List.of(
                new PlaceOrderCommand.OrderItemCommand(999L, 1)
        ));

        // Act & Assert
        assertThatThrownBy(() -> orderService.placeOrder(command))
                .isInstanceOf(ProductNotFoundException.class)
                .hasMessageContaining("商品が見つかりません");
    }

    @Test
    @DisplayName("注文合計金額 - 複数明細の合計が正しく計算される")
    void totalAmount_multipleItems() {
        // Arrange
        Order order = Order.create(
                new OrderId(1L),
                List.of(
                        new OrderItem(new ProductId(1L), "MacBook Pro", Money.of(248000L), 2),
                        new OrderItem(new ProductId(2L), "AirPods Pro", Money.of(39800L), 1)
                )
        );

        // Act
        Money total = order.totalAmount();

        // Assert: 248000 * 2 + 39800 * 1 = 535800
        assertThat(total.getAmount().longValue()).isEqualTo(535800L);
    }
}
