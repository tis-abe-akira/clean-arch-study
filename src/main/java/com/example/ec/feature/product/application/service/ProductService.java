package com.example.ec.feature.product.application.service;

import com.example.ec.feature.product.application.port.in.GetProductUseCase;
import com.example.ec.feature.product.application.port.out.ProductRepository;
import com.example.ec.feature.product.domain.exception.ProductNotFoundException;
import com.example.ec.feature.product.domain.model.Product;
import com.example.ec.feature.product.domain.model.ProductId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 商品ユースケース実装（Application Service）
 */
@Service
@Transactional(readOnly = true)
public class ProductService implements GetProductUseCase {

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
