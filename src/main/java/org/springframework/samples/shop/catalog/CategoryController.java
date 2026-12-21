
package org.springframework.samples.shop.catalog;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/categories")
public class CategoryController {

	@GetMapping
	public String listCategories() {
		return "redirect:/products";
	}

	@GetMapping("/{id}")
	public String categoryDetails(@PathVariable Long id) {
		return "redirect:/products";
	}

	@GetMapping("/new")
	public String newCategoryForm() {
		return "redirect:/products";
	}

	@GetMapping("/edit/{id}")
	public String editCategory(@PathVariable Long id) {
		return "redirect:/products";
	}

	@GetMapping("/delete/{id}")
	public String deleteCategory(@PathVariable Long id) {
		return "redirect:/products";
	}

	@GetMapping("/search")
	public String searchCategories() {
		return "redirect:/products";
	}

}