package org.springframework.samples.shop.catalog.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import org.springframework.samples.shop.catalog.model.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

	// Поиск заказов по имени клиента
	List<Order> findByCustomerNameContainingIgnoreCase(String customerName);

	// Поиск заказов по статусу
	List<Order> findByStatus(String status);

	// Заказы конкретного пользователя
	List<Order> findByUserUsername(String username);

}