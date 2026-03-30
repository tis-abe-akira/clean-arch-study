# EC サイト - Ports & Adapters 実装

Spring Boot + JPA + Maven で **Ports and Adapters（Hexagonal Architecture）** を使ったECサイトのデモ実装。

---

## パッケージ構成（Core / Feature 分離 + 依存の向きが全て内側）

```
src/main/java/com/example/ec/
│
├── core/                                ← ★ 共通基盤（Feature 非依存）
│   ├── domain/model/
│   │   └── Money.java                  # 共通 Value Object
│   ├── adapter/in/web/
│   │   └── GlobalExceptionHandler.java # 横断的エラーハンドラ
│   └── config/
│       └── DataInitializer.java        # サンプルデータ初期化
│
├── feature/
│   ├── order/                           ← 注文 Feature（独立した P&A 構造）
│   │   ├── domain/
│   │   │   ├── model/
│   │   │   │   ├── Order.java          # 注文（Aggregate Root）- @Entity なし
│   │   │   │   ├── OrderItem.java      # 注文明細
│   │   │   │   ├── OrderStatus.java    # 注文ステータス
│   │   │   │   └── OrderId.java        # 注文ID（Value Object）
│   │   │   └── exception/
│   │   │       └── OrderNotFoundException.java
│   │   ├── application/
│   │   │   ├── port/
│   │   │   │   ├── in/                 ← Inbound Ports（Use Case I/F）
│   │   │   │   │   ├── PlaceOrderUseCase.java
│   │   │   │   │   └── GetOrderUseCase.java
│   │   │   │   └── out/                ← Outbound Ports（Repository I/F）
│   │   │   │       └── OrderRepository.java
│   │   │   ├── service/
│   │   │   │   └── OrderService.java   # Use Case 実装
│   │   │   └── dto/
│   │   │       └── PlaceOrderCommand.java
│   │   └── adapter/
│   │       ├── in/web/                 ← Inbound Adapter（REST Controller）
│   │       │   ├── OrderController.java
│   │       │   └── dto/  (Request/Response DTO)
│   │       └── out/persistence/        ← Outbound Adapter（JPA 実装）
│   │           ├── OrderPersistenceAdapter.java
│   │           ├── entity/  (@Entity はここだけ)
│   │           ├── repository/  (Spring JpaRepository)
│   │           └── mapper/  (Domain ↔ JPA Entity 変換)
│   │
│   └── product/                         ← 商品 Feature（独立した P&A 構造）
│       ├── domain/
│       │   ├── model/
│       │   │   ├── Product.java        # 商品（Aggregate Root）- @Entity なし
│       │   │   └── ProductId.java      # 商品ID（Value Object）
│       │   └── exception/
│       │       ├── ProductNotFoundException.java
│       │       └── InsufficientStockException.java
│       ├── application/
│       │   ├── port/in/
│       │   │   └── GetProductUseCase.java
│       │   ├── port/out/
│       │   │   └── ProductRepository.java
│       │   └── service/
│       │       └── ProductService.java
│       └── adapter/
│           ├── in/web/
│           │   ├── ProductController.java
│           │   └── dto/  (ProductResponse DTO)
│           └── out/persistence/
│               ├── ProductPersistenceAdapter.java
│               ├── entity/  (@Entity はここだけ)
│               ├── repository/  (Spring JpaRepository)
│               └── mapper/  (Domain ↔ JPA Entity 変換)
│
└── EcCleanArchApplication.java
```

---

## Ports & Adapters の依存関係図

```mermaid
flowchart LR
    WEB["adapter.in.web\n─────────────────\nOrderController\nProductController"]

    subgraph PORT_IN["application.port.in（Inbound Ports）"]
        POU["PlaceOrderUseCase\n《interface》"]
        GOU["GetOrderUseCase\n《interface》"]
        GPU["GetProductUseCase\n《interface》"]
    end

    SVC["application.service\n─────────────────\nOrderService\nProductService"]

    subgraph PORT_OUT["application.port.out（Outbound Ports）"]
        OR["OrderRepository\n《interface》"]
        PR["ProductRepository\n《interface》"]
    end

    PERSIST["adapter.out.persistence\n─────────────────\nOrderPersistenceAdapter\nProductPersistenceAdapter\n+ Spring JPA / H2"]

    DOM["domain\n─────────────────\nOrder / OrderItem\nProduct / Money\n\n★ Spring/JPA 非依存"]

    WEB -->|"① uses"| PORT_IN
    SVC -.->|"② implements"| PORT_IN
    SVC -->|"③ uses"| PORT_OUT
    SVC -->|"④ uses"| DOM
    PERSIST -.->|"⑤ implements"| PORT_OUT
    PERSIST -->|"⑥ uses"| DOM

    style DOM fill:#fef9c3,stroke:#ca8a04,color:#000
    style PORT_IN fill:#dbeafe,stroke:#3b82f6,color:#000
    style PORT_OUT fill:#dbeafe,stroke:#3b82f6,color:#000
    style WEB fill:#f0fdf4,stroke:#16a34a,color:#000
    style PERSIST fill:#f0fdf4,stroke:#16a34a,color:#000
    style SVC fill:#faf5ff,stroke:#9333ea,color:#000
```

| レイヤー | 依存先 |
|---------|-------|
| `adapter.in.web` | `application.port.in` のみ |
| `application.service` | `application.port.in/out`, `domain` |
| `adapter.out.persistence` | `application.port.out`, `domain` |
| `domain` | **なし（完全独立）** |

---

## テスト結果

### Unit Test（mvn test）
```
Tests run: 4, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

テスト内容（Spring Context 不要・JPA 不要）:
- ✅ 正常な注文作成（在庫十分）
- ✅ 在庫不足でのエラー（`InsufficientStockException`）
- ✅ 存在しない商品IDでのエラー
- ✅ 複数明細の合計金額計算

### Live API テスト（curl）

**商品一覧 GET /api/products**
```json
[
  { "productId": 1, "name": "MacBook Pro 14インチ", "price": 248000, "stockQuantity": 5 },
  { "productId": 2, "name": "iPhone 15 Pro",        "price": 159800, "stockQuantity": 20 },
  ...5件
]
```

**注文作成 POST /api/orders** (MacBook×2 + AirPods×1)
```json
{
  "orderId": 1,
  "status": "PENDING",
  "totalAmount": 535800,
  "items": [
    { "productName": "MacBook Pro 14インチ", "quantity": 2, "subtotal": 496000 },
    { "productName": "AirPods Pro (第2世代)", "quantity": 1, "subtotal": 39800 }
  ]
}
```

**在庫不足エラー（999個注文）→ 409 Conflict**
```json
{
  "status": 409,
  "error": "在庫不足: 商品「MacBook Pro 14インチ」の在庫が不足しています。現在の在庫: 3, 要求数量: 999",
  "currentStock": 3,
  "requestedQuantity": 999
}
```

---

## アクセスポイント

| エンドポイント | 説明 |
|---|---|
| `GET /api/products` | 全商品一覧 |
| `GET /api/products/{id}` | 商品詳細 |
| `POST /api/orders` | 注文作成 |
| `GET /api/orders/{id}` | 注文詳細 |
| `GET /h2-console` | H2 DB コンソール |
