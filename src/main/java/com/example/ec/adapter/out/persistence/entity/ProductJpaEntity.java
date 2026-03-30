package com.example.ec.adapter.out.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 商品 JPA エンティティ
 *
 * ★ Ports and Adapters のポイント ★
 * - @Entity は adapter 層のこのクラスにのみ付与する
 * - ドメインモデル（Product）は @Entity を持たない純粋なJavaクラス
 * - このクラスはドメインモデルとは独立しており、DBスキーマに最適化できる
 */
@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(length = 1000)
    private String description;

    @Column(nullable = false)
    private Long priceAmount;  // ドメインの Money.amount を Long で保持

    @Column(nullable = false)
    private int stockQuantity;
}
