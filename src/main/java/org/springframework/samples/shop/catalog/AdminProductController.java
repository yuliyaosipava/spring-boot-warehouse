
package org.springframework.samples.shop.catalog;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminProductController {

	@GetMapping("/admin/products")
	public String redirectToProducts() {
		return "redirect:/products";
	}

	@GetMapping("/admin/products/new")
	public String redirectToNewProduct() {
		return "redirect:/products/new";
	}

}