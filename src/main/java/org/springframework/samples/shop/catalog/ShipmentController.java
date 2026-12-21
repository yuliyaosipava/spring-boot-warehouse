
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
public class ShipmentController {

	private final ProductService productService;

	private final StockOperationService operationService;

	public ShipmentController(ProductService productService, StockOperationService operationService) {
		this.productService = productService;
		this.operationService = operationService;
	}

	@GetMapping("/operations/shipment")
	@PreAuthorize("hasAnyRole('ADMIN', 'WAREHOUSE_OPERATOR')")
	public String shipmentForm(Model model) {
		model.addAttribute("products", productService.findAll());
		model.addAttribute("menu", "shipment");
		return "operations/shipment";
	}

	@PostMapping("/operations/shipment")
	@PreAuthorize("hasAnyRole('ADMIN', 'WAREHOUSE_OPERATOR')")
	public String shipProduct(@RequestParam Long productId, @RequestParam Integer quantity,
			@RequestParam(required = false) String note, Authentication authentication,
			RedirectAttributes redirectAttributes) {

		try {
			operationService.shipProduct(productId, quantity, authentication.getName(), note);

			redirectAttributes.addFlashAttribute("successMessage", "Отгрузка товара успешно оформлена");
		}
		catch (IllegalArgumentException ex) {
			redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
		}

		return "redirect:/operations/shipment";
	}

}