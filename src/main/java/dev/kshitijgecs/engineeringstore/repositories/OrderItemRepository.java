package dev.kshitijgecs.engineeringstore.repositories;

import dev.kshitijgecs.engineeringstore.entities.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
