package com.example.ec.feature.order.domain.model;

/**
 * 注文ステータス
 * ドメイン層 - Spring/JPA に非依存
 */
public enum OrderStatus {
    /** 注文受付中 */
    PENDING,
    /** 注文確定 */
    CONFIRMED,
    /** 発送済み */
    SHIPPED,
    /** キャンセル */
    CANCELLED
}
