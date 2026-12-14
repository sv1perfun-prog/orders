package com.bigtech.order.interfaces.rest.dto;

import com.bigtech.order.domain.model.Order;
import java.time.Instant;

public record OrderResponse(Long id, Long userId, Long productId, Instant createdAt, Instant updatedAt) {

    public static OrderResponse from(Order order) {
        return new OrderResponse(order.id(), order.userId(), order.productId(), order.createdAt(), order.updatedAt());
    }
}
