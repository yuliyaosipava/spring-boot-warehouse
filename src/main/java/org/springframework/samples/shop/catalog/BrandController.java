
package org.springframework.samples.shop.catalog;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/brands")
public class BrandController {

	@GetMapping
	public String listBrands() {
		return "redirect:/products";
	}

	@GetMapping("/{id}")
	public String brandDetails(@PathVariable Long id) {
		return "redirect:/products";
	}

	@GetMapping("/new")
	public String newBrandForm() {
		return "redirect:/products";
	}

	@GetMapping("/edit/{id}")
	public String editBrand(@PathVariable Long id) {
		return "redirect:/products";
	}

	@GetMapping("/delete/{id}")
	public String deleteBrand(@PathVariable Long id) {
		return "redirect:/products";
	}

}