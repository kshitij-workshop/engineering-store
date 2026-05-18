package dev.kshitijgecs.engineeringstore.repositories;

import dev.kshitijgecs.engineeringstore.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
