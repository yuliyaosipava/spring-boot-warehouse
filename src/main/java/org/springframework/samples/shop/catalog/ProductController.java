
package org.springframework.samples.shop.catalog;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.samples.shop.catalog.model.Product;
import org.springframework.samples.shop.catalog.model.Stock;
import org.springframework.samples.shop.catalog.repository.StockRepository;
import org.springframework.samples.shop.catalog.service.ProductService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/products")
public class ProductController {

	private final ProductService productService;

	private final StockRepository stockRepository;

	public ProductController(ProductService productService, StockRepository stockRepository) {
		this.productService = productService;
		this.stockRepository = stockRepository;
	}

	// Получение остатков с основного склада

	private void addStockQuantities(Model model) {

		Map<Long, Integer> stockQuantities = stockRepository.findByWarehouseId(1L)
			.stream()
			.collect(Collectors.toMap(Stock::getProductId, Stock::getQuantity, Integer::sum));

		model.addAttribute("stockQuantities", stockQuantities);
	}

	// Список товаров

	@GetMapping
	public String listProducts(Model model) {

		model.addAttribute("products", productService.findAll());

		addStockQuantities(model);

		return "products/productsList";
	}

	// Карточка товара

	@GetMapping("/{id}")
	public String productDetails(@PathVariable Long id, Model model) {

		Product product = productService.findById(id)
			.orElseThrow(() -> new IllegalArgumentException("Товар не найден: " + id));

		model.addAttribute("product", product);

		return "products/productDetails";
	}

	// Поиск и фильтрация товаров

	@GetMapping("/search")
	public String searchProducts(@RequestParam(required = false) String name,
			@RequestParam(required = false) String article, @RequestParam(required = false) String category,
			@RequestParam(required = false) String brand, Model model) {

		List<Product> products = productService.findAll();

		if (name != null && !name.isBlank()) {
			products = products.stream()
				.filter(p -> p.getName() != null && p.getName().toLowerCase().contains(name.toLowerCase()))
				.toList();
		}

		if (article != null && !article.isBlank()) {
			products = products.stream()
				.filter(p -> p.getArticle() != null && p.getArticle().toLowerCase().contains(article.toLowerCase()))
				.toList();
		}

		if (category != null && !category.isBlank()) {
			products = products.stream()
				.filter(p -> p.getCategory() != null && p.getCategory().equalsIgnoreCase(category))
				.toList();
		}

		if (brand != null && !brand.isBlank()) {
			products = products.stream()
				.filter(p -> p.getBrand() != null && p.getBrand().equalsIgnoreCase(brand))
				.toList();
		}

		model.addAttribute("products", products);
		model.addAttribute("name", name);
		model.addAttribute("article", article);
		model.addAttribute("category", category);
		model.addAttribute("brand", brand);

		addStockQuantities(model);

		return "products/productsList";
	}

	// Форма добавления товара

	@GetMapping("/new")
	@PreAuthorize("hasRole('ADMIN')")
	public String newProductForm(Model model) {

		model.addAttribute("product", new Product());

		return "products/productForm";
	}

	// Сохранение нового товара

	@PostMapping("/save")
	@PreAuthorize("hasRole('ADMIN')")
	public String saveProduct(@ModelAttribute Product product, Model model, RedirectAttributes redirectAttributes) {

		try {
			productService.save(product);

			redirectAttributes.addFlashAttribute("successMessage", "Товар успешно добавлен");

			return "redirect:/products";
		}
		catch (IllegalArgumentException ex) {
			model.addAttribute("product", product);
			model.addAttribute("errorMessage", ex.getMessage());

			return "products/productForm";
		}
	}

	// Форма редактирования товара

	@GetMapping("/edit/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public String editProduct(@PathVariable Long id, Model model) {

		Product product = productService.findById(id)
			.orElseThrow(() -> new IllegalArgumentException("Товар не найден: " + id));

		model.addAttribute("product", product);

		return "products/productEditForm";
	}

	// Обновление товара

	@PostMapping("/update/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public String updateProduct(@PathVariable Long id, @ModelAttribute Product formProduct, Model model,
			RedirectAttributes redirectAttributes) {

		Product existingProduct = productService.findById(id)
			.orElseThrow(() -> new IllegalArgumentException("Товар не найден: " + id));

		existingProduct.setArticle(formProduct.getArticle());
		existingProduct.setName(formProduct.getName());
		existingProduct.setDescription(formProduct.getDescription());
		existingProduct.setPrice(formProduct.getPrice());
		existingProduct.setCategory(formProduct.getCategory());
		existingProduct.setBrand(formProduct.getBrand());
		existingProduct.setImageUrl(formProduct.getImageUrl());
		existingProduct.setCountryOfOrigin(formProduct.getCountryOfOrigin());
		existingProduct.setPromotion(formProduct.isPromotion());

		try {
			productService.save(existingProduct);

			redirectAttributes.addFlashAttribute("successMessage", "Данные товара успешно обновлены");

			return "redirect:/products/" + id;
		}
		catch (IllegalArgumentException ex) {
			model.addAttribute("product", existingProduct);
			model.addAttribute("errorMessage", ex.getMessage());

			return "products/productEditForm";
		}
	}

	// Удаление товара

	@PostMapping("/delete/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public String deleteProduct(@PathVariable Long id, RedirectAttributes redirectAttributes) {

		try {
			productService.deleteById(id);

			redirectAttributes.addFlashAttribute("successMessage", "Товар удалён");
		}
		catch (Exception ex) {
			redirectAttributes.addFlashAttribute("errorMessage",
					"Не удалось удалить товар. Возможно, он используется " + "в складских остатках или операциях.");
		}

		return "redirect:/products";
	}

}