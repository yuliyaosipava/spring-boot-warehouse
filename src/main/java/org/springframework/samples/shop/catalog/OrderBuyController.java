package org.springframework.samples.shop.catalog;

import org.springframework.samples.shop.catalog.model.Product;
import org.springframework.samples.shop.catalog.model.User;
import org.springframework.samples.shop.catalog.repository.ProductRepository;
import org.springframework.samples.shop.catalog.repository.UserRepository;
import org.springframework.samples.shop.catalog.service.OrderBuyService;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/order")
public class OrderBuyController {

	private final ProductRepository productRepository;

	private final UserRepository userRepository;

	private final OrderBuyService orderBuyService;

	public OrderBuyController(ProductRepository productRepository, UserRepository userRepository,
			OrderBuyService orderBuyService) {

		this.productRepository = productRepository;
		this.userRepository = userRepository;
		this.orderBuyService = orderBuyService;
	}

	// =========================================================
	// ПОКУПКА ТОВАРА
	// =========================================================

	@GetMapping("/buy/{id}")
	public String buyProduct(@PathVariable Long id, Model model, Authentication authentication) {

		User user = getCurrentUser(authentication);

		Product product = getProduct(id);

		model.addAttribute("product", product);
		model.addAttribute("user", user);

		return "orders/confirm";
	}

	// =========================================================
	// СТАРЫЙ URL — ДОСТАВКА
	// Оставляем для совместимости
	// =========================================================

	@GetMapping("/buy/delivery/{id}")
	public String buyDelivery(@PathVariable Long id, Model model, Authentication authentication) {

		User user = getCurrentUser(authentication);

		Product product = getProduct(id);

		model.addAttribute("product", product);
		model.addAttribute("user", user);

		model.addAttribute("defaultOrderType", "DELIVERY");

		return "orders/confirm";
	}

	// =========================================================
	// СТАРЫЙ URL — САМОВЫВОЗ
	// Оставляем для совместимости
	// =========================================================

	@GetMapping("/buy/pickup/{id}")
	public String buyPickup(@PathVariable Long id, Model model, Authentication authentication) {

		User user = getCurrentUser(authentication);

		Product product = getProduct(id);

		model.addAttribute("product", product);
		model.addAttribute("user", user);

		model.addAttribute("defaultOrderType", "PICKUP");

		return "orders/confirm";
	}

	// =========================================================
	// ПОДТВЕРЖДЕНИЕ ПОКУПКИ
	// =========================================================

	@PostMapping("/submit")
	public String submitOrder(@RequestParam Long productId, @RequestParam String orderType,
			@RequestParam String paymentMethod, @RequestParam String customerName, @RequestParam String email,
			@RequestParam(required = false) String address, Authentication authentication) {

		User user = getCurrentUser(authentication);

		/*
		 * Если имя не указано — используем имя пользователя.
		 */
		String finalName = customerName != null && !customerName.isBlank() ? customerName : user.getUsername();

		/*
		 * Если email не указан — используем email пользователя.
		 */
		String finalEmail = email != null && !email.isBlank() ? email : user.getEmail();

		/*
		 * Для самовывоза адрес доставки не нужен.
		 */
		String finalAddress = address;

		if ("PICKUP".equals(orderType)) {
			finalAddress = null;
		}

		orderBuyService.createSingleProductOrder(productId, orderType, paymentMethod, finalName, finalEmail,
				finalAddress, user.getUsername());

		return "redirect:/my-orders";
	}

	// =========================================================
	// ПОЛУЧЕНИЕ ТОВАРА
	// =========================================================

	private Product getProduct(Long id) {

		return productRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Товар не найден: " + id));
	}

	// =========================================================
	// ПОЛУЧЕНИЕ ТЕКУЩЕГО ПОЛЬЗОВАТЕЛЯ
	// =========================================================

	private User getCurrentUser(Authentication authentication) {

		if (authentication == null || !authentication.isAuthenticated()) {

			throw new IllegalArgumentException("Пользователь не авторизован");
		}

		String username = authentication.getName();

		return userRepository.findByUsername(username)
			.orElseThrow(() -> new IllegalArgumentException("Пользователь не найден: " + username));
	}

}