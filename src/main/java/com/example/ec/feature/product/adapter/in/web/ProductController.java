package com.example.ec.feature.product.adapter.in.web;

import com.example.ec.feature.product.adapter.in.web.dto.ProductResponse;
import com.example.ec.feature.product.application.port.in.GetProductUseCase;
import com.example.ec.feature.product.domain.model.ProductId;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 商品 REST Controller（Inbound Adapter）
 */
@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final GetProductUseCase getProductUseCase;

    public ProductController(GetProductUseCase getProductUseCase) {
        this.getProductUseCase = getProductUseCase;
    }

    @GetMapping
    public ResponseEntity<List<ProductResponse>> getAllProducts() {
        List<ProductResponse> products = getProductUseCase.getAllProducts()
                .stream()
                .map(ProductResponse::from)
                .collect(Collectors.toList());
        return ResponseEntity.ok(products);
    }

    @GetMapping("/{productId}")
    public ResponseEntity<ProductResponse> getProduct(@PathVariable Long productId) {
        var product = getProductUseCase.getProduct(new ProductId(productId));
        return ResponseEntity.ok(ProductResponse.from(product));
    }
}
