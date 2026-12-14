package com.bigtech.order.interfaces.rest.dto;

import jakarta.validation.constraints.NotNull;

public record CreateOrderRequest(@NotNull Long productId) {
}
