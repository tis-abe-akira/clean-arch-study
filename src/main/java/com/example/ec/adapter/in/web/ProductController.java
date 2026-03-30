package com.example.ec.adapter.in.web;

import com.example.ec.adapter.in.web.dto.ProductResponse;
import com.example.ec.application.port.in.GetProductUseCase;
import com.example.ec.domain.model.ProductId;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 商品 REST Controller（Inbound Adapter）
 *
 * ★ Ports and Adapters のポイント ★
 * - Inbound Port（GetProductUseCase）にのみ依存する
 * - Spring の @RestController は adapter 層にのみ存在する
 */
@RestController
@RequestMapping("/api/products")
public class ProductController {

    // Inbound Port（インターフェース）に依存
    private final GetProductUseCase getProductUseCase;

    public ProductController(GetProductUseCase getProductUseCase) {
        this.getProductUseCase = getProductUseCase;
    }

    /**
     * 全商品一覧取得 GET /api/products
     */
    @GetMapping
    public ResponseEntity<List<ProductResponse>> getAllProducts() {
        List<ProductResponse> products = getProductUseCase.getAllProducts()
                .stream()
                .map(ProductResponse::from)
                .collect(Collectors.toList());
        return ResponseEntity.ok(products);
    }

    /**
     * 商品詳細取得 GET /api/products/{productId}
     */
    @GetMapping("/{productId}")
    public ResponseEntity<ProductResponse> getProduct(@PathVariable Long productId) {
        var product = getProductUseCase.getProduct(new ProductId(productId));
        return ResponseEntity.ok(ProductResponse.from(product));
    }
}
