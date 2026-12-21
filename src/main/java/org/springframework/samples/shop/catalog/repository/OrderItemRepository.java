package org.springframework.samples.shop.catalog.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.samples.shop.catalog.model.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

}