package org.ghizlane.orderservice.repositories;


import org.ghizlane.orderservice.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, String> {
}
