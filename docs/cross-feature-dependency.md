# Feature 間依存の考察

## 現状の問題

現在、`feature/order` は `feature/product` に直接依存している。

```
feature/order/application/service/OrderService.java
  → import feature.product.application.port.out.ProductRepository  ← 他Featureのポートに直接依存
  → import feature.product.domain.model.Product                     ← 他Featureのドメインモデルに依存
  → import feature.product.domain.model.ProductId

feature/order/domain/model/OrderItem.java
  → import feature.product.domain.model.ProductId                   ← ドメイン層でも他Featureに依存
```

Feature が本当に「独立」しているとは言えない状態であり、Product を別マイクロサービスに切り出そうとした瞬間に、この依存が壁になる。

---

## 解決アプローチ（3段階）

### 1. 最小限の改善：共有IDを core に移動

`ProductId` を `core/domain/model/` に移動する。ドメイン層の依存は「識別子だけ」に絞り込む。

- **メリット**: 簡単。`OrderItem` が Product の内部構造（`Product` クラス自体）を知らなくなる
- **限界**: `OrderService` が `ProductRepository` を直接使う構造は残る

### 2. 中程度の改善：Order 用のポートを自前で定義（推奨）

Order Feature が Product Feature のポートを直接使うのではなく、**Order が必要とする情報だけを返す自前のポート**を定義する。

```java
// feature/order/application/port/out/ProductQueryPort.java
public interface ProductQueryPort {
    ProductInfo findById(Long productId);  // Order が必要な情報だけ
    void decreaseStock(Long productId, int quantity);
}
```

Product Feature 側の Adapter がこのポートを実装する（または core に置いたオーケストレーターが対応する）。

- **メリット**: Order は Product のドメインモデル/ポート定義を一切知らない。完全に分離
- **コスト**: Adapter がもう1層増える

### 3. 本格的な分離：ドメインイベント方式

注文が作成されたら `OrderPlacedEvent` を発火し、Product 側のイベントリスナーが受け取って在庫を減らす。

```java
// Order側: 注文を作って保存 → イベント発行
// Product側: イベント受信 → 在庫引き当て
```

- **メリット**: Feature 間に一切の直接依存がない。マイクロサービス化が容易
- **コスト**: 結果整合性（Eventual Consistency）になる。補償トランザクション（在庫不足時のロールバック等）の設計が必要

---

## 結論

現状のモノリスであれば、**アプローチ2（Order 用の自前ポート定義）が最もバランスが良い**。

- アプローチ1は簡単だが本質的な問題（`OrderService` → `ProductRepository`）が残る
- アプローチ3はマイクロサービス化を見据えるなら正解だが、モノリスでは過剰設計になりやすい
- アプローチ2なら「Order は自分に必要なポートだけ知っている」という原則が徹底でき、将来アプローチ3に進化させる土台にもなる
