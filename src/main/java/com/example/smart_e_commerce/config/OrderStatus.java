package com.example.smart_e_commerce.config;

import lombok.Getter;

@Getter
public enum OrderStatus {
    CREATED,
    CONFIRMED,
    PAID,
    PACKED,
    SHIPPED,
    DELIVERED,
    CANCELLED,
    REFUNDED
}
