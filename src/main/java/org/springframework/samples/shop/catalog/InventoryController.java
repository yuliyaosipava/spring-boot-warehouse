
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
public class InventoryController {

	private final ProductService productService;

	private final StockOperationService operationService;

	public InventoryController(ProductService productService, StockOperationService operationService) {
		this.productService = productService;
		this.operationService = operationService;
	}

	@GetMapping("/inventory")
	@PreAuthorize("hasAnyRole('ADMIN', 'WAREHOUSE_OPERATOR')")
	public String inventoryForm(Model model) {
		model.addAttribute("products", productService.findAll());
		model.addAttribute("menu", "inventory");
		return "operations/inventory";
	}

	@PostMapping("/inventory")
	@PreAuthorize("hasAnyRole('ADMIN', 'WAREHOUSE_OPERATOR')")
	public String inventoryProduct(@RequestParam Long productId, @RequestParam Integer actualQuantity,
			@RequestParam(required = false) String note, Authentication authentication,
			RedirectAttributes redirectAttributes) {

		try {
			operationService.inventoryProduct(productId, actualQuantity, authentication.getName(), note);

			redirectAttributes.addFlashAttribute("successMessage", "Инвентаризация успешно проведена");
		}
		catch (IllegalArgumentException ex) {
			redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
		}

		return "redirect:/inventory";
	}

}
