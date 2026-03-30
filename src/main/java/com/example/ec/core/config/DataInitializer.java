package com.example.ec.core.config;

import com.example.ec.feature.product.adapter.out.persistence.entity.ProductJpaEntity;
import com.example.ec.feature.product.adapter.out.persistence.repository.ProductJpaRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * サンプルデータ初期化（Core - 設定/初期化）
 *
 * アプリ起動時にH2インメモリDBに商品サンプルデータを投入する。
 */
@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private final ProductJpaRepository productJpaRepository;

    public DataInitializer(ProductJpaRepository productJpaRepository) {
        this.productJpaRepository = productJpaRepository;
    }

    @Override
    public void run(String... args) {
        log.info("=== サンプルデータ初期化開始 ===");

        productJpaRepository.save(new ProductJpaEntity(
                null, "MacBook Pro 14インチ",
                "Apple M3 Pro チップ搭載の高性能ノートPC。クリエイターやエンジニアに最適。",
                248000L, 5));

        productJpaRepository.save(new ProductJpaEntity(
                null, "iPhone 15 Pro",
                "A17 Pro チップ搭載。チタニウムデザインのフラッグシップスマートフォン。",
                159800L, 20));

        productJpaRepository.save(new ProductJpaEntity(
                null, "AirPods Pro (第2世代)",
                "アクティブノイズキャンセリング搭載。H2チップで最高の音質を体験。",
                39800L, 50));

        productJpaRepository.save(new ProductJpaEntity(
                null, "Apple Watch Series 9",
                "血中酸素ウェルネスアプリ、ECG、カーボンニュートラルモデル。",
                59800L, 15));

        productJpaRepository.save(new ProductJpaEntity(
                null, "iPad Air M2",
                "M2チップ搭載 11インチ iPad Air。軽量で薄型のオールラウンダー。",
                98800L, 10));

        log.info("=== サンプルデータ初期化完了: 5件の商品を登録 ===");
    }
}
