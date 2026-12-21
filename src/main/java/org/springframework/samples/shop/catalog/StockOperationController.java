
package org.springframework.samples.shop.catalog;

import org.springframework.samples.shop.catalog.service.ProductService;
import org.springframework.samples.shop.catalog.service.StockOperationService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class StockOperationController {

	private final ProductService productService;

	private final StockOperationService operationService;

	public StockOperationController(ProductService productService, StockOperationService operationService) {
		this.productService = productService;
		this.operationService = operationService;
	}

	// Форма поступления
	@GetMapping("/operations/receipt")
	@PreAuthorize("hasAnyRole('ADMIN', 'WAREHOUSE_OPERATOR')")
	public String receiptForm(Model model) {
		model.addAttribute("products", productService.findAll());
		model.addAttribute("menu", "receipt");

		return "operations/receipt";
	}

	// Сохранение поступления
	@PostMapping("/operations/receipt")
	@PreAuthorize("hasAnyRole('ADMIN', 'WAREHOUSE_OPERATOR')")
	public String receiveProduct(@RequestParam Long productId, @RequestParam Integer quantity,
			@RequestParam(required = false) String note, Authentication authentication,
			RedirectAttributes redirectAttributes) {

		try {
			operationService.receiveProduct(productId, quantity, authentication.getName(), note);

			redirectAttributes.addFlashAttribute("successMessage", "Поступление товара успешно оформлено");

		}
		catch (IllegalArgumentException ex) {
			redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
		}

		return "redirect:/operations/receipt";
	}

}