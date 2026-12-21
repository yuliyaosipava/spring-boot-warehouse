package org.springframework.samples.shop.catalog;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.samples.shop.catalog.model.Order;
import org.springframework.samples.shop.catalog.service.OrderService;

@Controller
public class OrdersController {

	private final OrderService orderService;

	public OrdersController(OrderService orderService) {
		this.orderService = orderService;
	}

	// ==========================================
	// ADMIN — ВСЕ ЗАКАЗЫ
	// ==========================================

	@GetMapping("/orders")
	@PreAuthorize("hasRole('ADMIN')")
	public String listOrders(Model model) {

		model.addAttribute("orders", orderService.findAll());

		return "orders/ordersList";
	}

	// ==========================================
	// ADMIN — ДЕТАЛИ ЗАКАЗА
	// ==========================================

	@GetMapping("/orders/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public String viewOrder(@PathVariable Long id, Model model) {

		Order order = orderService.findById(id)
			.orElseThrow(() -> new IllegalArgumentException("Заказ не найден: " + id));

		model.addAttribute("order", order);

		return "orders/orderDetails";
	}

	// ==========================================
	// ADMIN — ФОРМА РЕДАКТИРОВАНИЯ
	// ==========================================

	@GetMapping("/orders/edit/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public String editOrder(@PathVariable Long id, Model model) {

		Order order = orderService.findById(id)
			.orElseThrow(() -> new IllegalArgumentException("Заказ не найден: " + id));

		model.addAttribute("order", order);

		return "orders/orderEditForm";
	}

	// ==========================================
	// ADMIN — СОХРАНЕНИЕ ИЗМЕНЕНИЙ
	// ==========================================

	@PostMapping("/orders/update/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public String updateOrder(@PathVariable Long id, @RequestParam String status) {

		Order order = orderService.findById(id)
			.orElseThrow(() -> new IllegalArgumentException("Заказ не найден: " + id));

		// Проверяем допустимый статус

		if (!"NEW".equals(status) && !"PAID".equals(status) && !"PROCESSING".equals(status) && !"SHIPPED".equals(status)
				&& !"COMPLETED".equals(status) && !"CANCELLED".equals(status)) {

			throw new IllegalArgumentException("Недопустимый статус заказа: " + status);
		}

		order.setStatus(status);

		orderService.save(order);

		return "redirect:/orders/" + id;
	}

	// ==========================================
	// ADMIN — УДАЛЕНИЕ ЗАКАЗА
	// ==========================================

	@GetMapping("/orders/delete/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public String deleteOrder(@PathVariable Long id) {

		Order order = orderService.findById(id)
			.orElseThrow(() -> new IllegalArgumentException("Заказ не найден: " + id));

		// Удалять можно только завершённые
		// или отменённые заказы

		if (!"COMPLETED".equals(order.getStatus()) && !"CANCELLED".equals(order.getStatus())) {

			throw new IllegalArgumentException("Можно удалить только завершённый или отменённый заказ");
		}

		orderService.deleteById(id);

		return "redirect:/orders";
	}

	// ==========================================
	// USER — МОИ ЗАКАЗЫ
	// ==========================================

	@GetMapping("/my-orders")
	@PreAuthorize("hasRole('USER')")
	public String myOrders(Model model, Authentication authentication) {

		if (authentication == null || !authentication.isAuthenticated()) {

			return "redirect:/login";
		}

		String username = authentication.getName();

		model.addAttribute("orders", orderService.findByUsername(username));

		return "orders/myOrders";
	}

}