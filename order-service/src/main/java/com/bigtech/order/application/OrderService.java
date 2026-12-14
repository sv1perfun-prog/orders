package com.bigtech.order.application;

import com.bigtech.order.domain.exception.OrderNotFoundException;
import com.bigtech.order.domain.exception.ProductNotFoundException;
import com.bigtech.order.domain.model.Order;
import com.bigtech.order.domain.port.ProductCatalog;
import com.bigtech.order.domain.repository.OrderRepository;
import java.time.Instant;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {

    private final OrderRepository orders;
    private final ProductCatalog productCatalog;

    public OrderService(OrderRepository orders, ProductCatalog productCatalog) {
        this.orders = orders;
        this.productCatalog = productCatalog;
    }

    @Transactional
    public Order placeOrder(Long userId, Long productId) {
        if (!productCatalog.exists(productId)) {
            throw new ProductNotFoundException(productId);
        }
        Instant now = Instant.now();
        return orders.save(new Order(null, userId, productId, now, now));
    }

    @Transactional(readOnly = true)
    public List<Order> listOrders(Long userId) {
        return orders.findByUserId(userId);
    }

    /** Returns the order only if it belongs to the user; otherwise it looks like it does not exist. */
    @Transactional(readOnly = true)
    public Order getOrder(Long userId, Long orderId) {
        return orders.findById(orderId)
                .filter(order -> order.userId().equals(userId))
                .orElseThrow(() -> new OrderNotFoundException(orderId));
    }
}
