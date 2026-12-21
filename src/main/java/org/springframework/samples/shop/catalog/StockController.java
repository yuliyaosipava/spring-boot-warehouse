
package org.springframework.samples.shop.catalog;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.samples.shop.catalog.model.Product;
import org.springframework.samples.shop.catalog.model.Stock;
import org.springframework.samples.shop.catalog.repository.StockRepository;
import org.springframework.samples.shop.catalog.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StockController {

	private final ProductService productService;

	private final StockRepository stockRepository;

	public StockController(ProductService productService, StockRepository stockRepository) {
		this.productService = productService;
		this.stockRepository = stockRepository;
	}

	@GetMapping("/stock")
	public String stock(Model model) {

		List<Product> products = productService.findAll();

		Map<Long, Integer> stockQuantities = stockRepository.findByWarehouseId(1L)
			.stream()
			.collect(Collectors.toMap(Stock::getProductId, Stock::getQuantity, Integer::sum));

		model.addAttribute("products", products);
		model.addAttribute("stockQuantities", stockQuantities);

		return "stock/stockList";
	}

}