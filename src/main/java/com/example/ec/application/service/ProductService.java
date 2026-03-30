package com.example.ec.application.service;

import com.example.ec.application.port.in.GetProductUseCase;
import com.example.ec.application.port.out.ProductRepository;
import com.example.ec.domain.exception.ProductNotFoundException;
import com.example.ec.domain.model.Product;
import com.example.ec.domain.model.ProductId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 商品ユースケース実装（Application Service）
 *
 * ★ Ports and Adapters のポイント ★
 * - Inbound Port（GetProductUseCase）を実装する
 * - Outbound Port（ProductRepository）のインターフェースに依存する
 */
@Service
@Transactional(readOnly = true)
public class ProductService implements GetProductUseCase {

    // Outbound Port（インターフェース）に依存。JPA実装クラスには依存しない
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product getProduct(ProductId productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException(productId));
    }
}
