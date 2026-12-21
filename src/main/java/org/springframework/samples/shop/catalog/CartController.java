
package org.springframework.samples.shop.catalog;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/cart")
public class CartController {

	@GetMapping
	public String viewCart() {
		return "redirect:/stock";
	}

	@GetMapping("/add/{id}")
	public String addToCart() {
		return "redirect:/stock";
	}

	@GetMapping("/clear")
	public String clearCart() {
		return "redirect:/stock";
	}

	@GetMapping("/checkout")
	public String checkout() {
		return "redirect:/stock";
	}

	@PostMapping("/checkout/confirm")
	public String confirmCheckout() {
		return "redirect:/stock";
	}

}