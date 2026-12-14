package com.bigtech.order.infrastructure.persistence;

import com.bigtech.order.domain.model.Order;
import com.bigtech.order.domain.repository.OrderRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

/** Adapter that maps the domain {@link OrderRepository} port onto Spring Data JPA. */
@Repository
class JpaOrderRepository implements OrderRepository {

    private final SpringDataOrderRepository jpa;

    JpaOrderRepository(SpringDataOrderRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Order save(Order order) {
        // Only inserts are supported at this stage: orders are not edited yet.
        OrderEntity entity = new OrderEntity();
        entity.setUserId(order.userId());
        entity.setProductId(order.productId());
        entity.setCreatedAt(order.createdAt());
        entity.setUpdatedAt(order.updatedAt());
        return toDomain(jpa.save(entity));
    }

    @Override
    public Optional<Order> findById(Long id) {
        return jpa.findById(id).map(JpaOrderRepository::toDomain);
    }

    @Override
    public List<Order> findByUserId(Long userId) {
        return jpa.findByUserIdOrderByCreatedAtDesc(userId).stream().map(JpaOrderRepository::toDomain).toList();
    }

    private static Order toDomain(OrderEntity e) {
        return new Order(e.getId(), e.getUserId(), e.getProductId(), e.getCreatedAt(), e.getUpdatedAt());
    }
}
