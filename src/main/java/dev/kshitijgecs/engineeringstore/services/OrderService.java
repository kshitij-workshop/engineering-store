package dev.kshitijgecs.engineeringstore.services;

import dev.kshitijgecs.engineeringstore.dto.OrderItemRequest;
import dev.kshitijgecs.engineeringstore.dto.OrderRequest;
import dev.kshitijgecs.engineeringstore.entities.Order;
import dev.kshitijgecs.engineeringstore.entities.OrderItem;
import dev.kshitijgecs.engineeringstore.entities.Product;
import dev.kshitijgecs.engineeringstore.repositories.OrderRepository;
import dev.kshitijgecs.engineeringstore.repositories.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    @Transactional
    public Order createOrder(OrderRequest orderRequest) {
        List<OrderItem> orderItems = new ArrayList<>();

        BigDecimal totalPrice = BigDecimal.ZERO;
        Order order = new Order();
        order.setCustomerName(orderRequest.getCustomerName());
        order.setCustomerEmail(orderRequest.getCustomerEmail());
        order.setStatus("CONFIRMED");

        for(OrderItemRequest itemRequest : orderRequest.getItems()) {
            Product product = productRepository.findById(
                    itemRequest.getProductId()
            ).orElseThrow(() -> new RuntimeException("product not found with id " + itemRequest.getProductId()));

            if(product.getStockQuantity() < itemRequest.getQuantity())
                    throw new RuntimeException("Not enough stock for " + itemRequest.getProductId());

            // Calculate total price
            BigDecimal priceOfItem = product.getPrice()
                    .multiply(BigDecimal.valueOf(itemRequest.getQuantity()));
            totalPrice = totalPrice.add(priceOfItem);

            // update the product table with latest product quantity
             product.setStockQuantity(
                     product.getStockQuantity() - itemRequest.getQuantity()
             );

             productRepository.save(product);

             // Builder pattern to make object
            OrderItem orderItem = OrderItem.builder()
                    .order(order)
                    .product(product)
                    .quantity(itemRequest.getQuantity())
                    .priceAtPurchase(product.getPrice())
                    .build();

            orderItems.add(orderItem);
        }

        order.setOrderItems(orderItems);
        order.setTotalPrice(totalPrice);

        return orderRepository.save(order);
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id " + id));
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

}
