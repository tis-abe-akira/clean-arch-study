package com.example.ec;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * EC サイト - Ports and Adapters (Hexagonal Architecture) デモ
 *
 * パッケージ構成:
 *   com.example.ec
 *   ├── domain/           ← ドメイン層（Spring/JPA 非依存）
 *   │   ├── model/        ← エンティティ、Value Object
 *   │   └── exception/    ← ドメイン例外
 *   ├── application/      ← アプリケーション層
 *   │   ├── port/
 *   │   │   ├── in/       ← Inbound Ports（Use Case インターフェース）
 *   │   │   └── out/      ← Outbound Ports（Repository インターフェース）
 *   │   ├── service/      ← Use Case 実装
 *   │   └── dto/          ← コマンド DTO
 *   └── adapter/          ← アダプター層
 *       ├── in/web/       ← REST Controller（Inbound Adapter）
 *       └── out/persistence/ ← JPA Adapter（Outbound Adapter）
 */
@SpringBootApplication
public class EcCleanArchApplication {

    public static void main(String[] args) {
        SpringApplication.run(EcCleanArchApplication.class, args);
    }
}
