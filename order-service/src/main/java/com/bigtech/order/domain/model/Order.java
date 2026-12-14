package com.bigtech.order.domain.model;

import java.time.Instant;

/** An order stores only the IDs of the user and the product, never copies of their data. */
public record Order(Long id, Long userId, Long productId, Instant createdAt, Instant updatedAt) {
}
