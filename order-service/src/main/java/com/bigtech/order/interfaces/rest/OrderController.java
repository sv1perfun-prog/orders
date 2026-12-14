package com.bigtech.order.interfaces.rest;

import com.bigtech.order.application.OrderService;
import com.bigtech.order.interfaces.rest.dto.CreateOrderRequest;
import com.bigtech.order.interfaces.rest.dto.OrderResponse;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<OrderResponse> create(@AuthenticationPrincipal Long userId,
                                                @Valid @RequestBody CreateOrderRequest request) {
        var order = orderService.placeOrder(userId, request.productId());
        return ResponseEntity.status(HttpStatus.CREATED).body(OrderResponse.from(order));
    }

    @GetMapping
    public List<OrderResponse> list(@AuthenticationPrincipal Long userId) {
        return orderService.listOrders(userId).stream().map(OrderResponse::from).toList();
    }

    @GetMapping("/{id}")
    public OrderResponse get(@AuthenticationPrincipal Long userId, @PathVariable Long id) {
        return OrderResponse.from(orderService.getOrder(userId, id));
    }
}
