
package org.springframework.samples.shop.catalog.service;

import java.util.List;
import java.util.Optional;

import org.springframework.samples.shop.catalog.model.Order;
import org.springframework.samples.shop.catalog.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {

	private final OrderRepository orderRepository;

	public OrderService(OrderRepository orderRepository) {
		this.orderRepository = orderRepository;
	}

	/**
	 * Создание покупательских заказов отключено. Для складской системы используются
	 * операции поступления, отгрузки и инвентаризации.
	 */
	@Transactional
	public Order createOrder(List<Long> cartItems, String username, String orderType, String paymentMethod,
			String address) {

		throw new UnsupportedOperationException(
				"Создание покупательских заказов отключено. " + "Используйте складские операции.");
	}

	@Transactional(readOnly = true)
	public List<Order> findAll() {
		return orderRepository.findAll();
	}

	@Transactional(readOnly = true)
	public Optional<Order> findById(Long id) {
		return orderRepository.findById(id);
	}

	@Transactional(readOnly = true)
	public List<Order> findByUsername(String username) {
		return orderRepository.findByUserUsername(username);
	}

	@Transactional
	public Order save(Order order) {
		return orderRepository.save(order);
	}

	@Transactional
	public void deleteById(Long id) {

		Order order = orderRepository.findById(id)
			.orElseThrow(() -> new IllegalArgumentException("Заказ не найден: " + id));

		if (!"COMPLETED".equals(order.getStatus()) && !"CANCELLED".equals(order.getStatus())) {

			throw new IllegalArgumentException("Можно удалить только завершённый или отменённый заказ");
		}

		orderRepository.delete(order);
	}

}