package org.springframework.samples.shop.catalog;

import java.security.Principal;

import org.springframework.samples.shop.catalog.model.Order;
import org.springframework.samples.shop.catalog.model.User;
import org.springframework.samples.shop.catalog.repository.UserRepository;
import org.springframework.samples.shop.catalog.service.OrderService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class OrderPaymentController {

	private final OrderService orderService;

	private final UserRepository userRepository;

	public OrderPaymentController(OrderService orderService, UserRepository userRepository) {

		this.orderService = orderService;
		this.userRepository = userRepository;
	}

	// ==========================================================
	// СТРАНИЦА ОПЛАТЫ ЗАКАЗА
	// ==========================================================

	@GetMapping("/orders/{id}/payment")
	public String payment(@PathVariable Long id, Model model, Principal principal) {

		Order order = orderService.findById(id)
			.orElseThrow(() -> new IllegalArgumentException("Заказ не найден: " + id));

		checkOrderAccess(order, principal);

		// Если заказ уже обработан, повторная оплата не нужна
		if (!"NEW".equals(order.getStatus())) {
			return "redirect:/my-orders";
		}

		model.addAttribute("order", order);

		return "orders/payment";
	}

	// ==========================================================
	// ОПЛАТА СЕЙЧАС
	// ==========================================================

	@PostMapping("/orders/{id}/payment/now")
	public String payNow(@PathVariable Long id, Principal principal) {

		Order order = orderService.findById(id)
			.orElseThrow(() -> new IllegalArgumentException("Заказ не найден: " + id));

		checkOrderAccess(order, principal);

		// Оплачивать можно только новый заказ
		if (!"NEW".equals(order.getStatus())) {
			return "redirect:/my-orders";
		}

		// Реальной платёжной системы пока нет
		order.setStatus("PAID");

		orderService.save(order);

		return "redirect:/my-orders";
	}

	// ==========================================================
	// ОПЛАТА ПРИ ПОЛУЧЕНИИ
	// ==========================================================

	@PostMapping("/orders/{id}/payment/cash")
	public String payOnReceipt(@PathVariable Long id, Principal principal) {

		Order order = orderService.findById(id)
			.orElseThrow(() -> new IllegalArgumentException("Заказ не найден: " + id));

		checkOrderAccess(order, principal);

		// Если способ оплаты уже выбран, повторно менять статус не нужно
		if (!"NEW".equals(order.getStatus())) {
			return "redirect:/my-orders";
		}

		order.setStatus("PAY_ON_RECEIPT");

		orderService.save(order);

		return "redirect:/my-orders";
	}

	// ==========================================================
	// ПРОВЕРКА ДОСТУПА К ЗАКАЗУ
	// ==========================================================

	private void checkOrderAccess(Order order, Principal principal) {

		if (principal == null) {

			throw new IllegalArgumentException("Пользователь не авторизован");
		}

		String username = principal.getName();

		User user = userRepository.findByUsername(username)
			.orElseThrow(() -> new IllegalArgumentException("Пользователь не найден: " + username));

		// ======================================================
		// ADMIN может работать с любым заказом
		// ======================================================

		boolean isAdmin = user.getRole() != null && "ADMIN".equals(user.getRole().getName());

		if (isAdmin) {
			return;
		}

		// ======================================================
		// USER может работать только со своим заказом
		// ======================================================

		if (order.getUser() == null || !order.getUser().getId().equals(user.getId())) {

			throw new IllegalArgumentException("У вас нет доступа к этому заказу");
		}
	}

}