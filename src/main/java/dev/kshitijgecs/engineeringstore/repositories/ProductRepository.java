package dev.kshitijgecs.engineeringstore.repositories;

import dev.kshitijgecs.engineeringstore.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
