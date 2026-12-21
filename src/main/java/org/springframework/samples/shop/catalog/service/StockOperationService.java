
package org.springframework.samples.shop.catalog.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.samples.shop.catalog.model.OperationItem;
import org.springframework.samples.shop.catalog.model.Product;
import org.springframework.samples.shop.catalog.model.Stock;
import org.springframework.samples.shop.catalog.model.StockOperation;
import org.springframework.samples.shop.catalog.model.User;
import org.springframework.samples.shop.catalog.repository.OperationItemRepository;
import org.springframework.samples.shop.catalog.repository.ProductRepository;
import org.springframework.samples.shop.catalog.repository.StockOperationRepository;
import org.springframework.samples.shop.catalog.repository.StockRepository;
import org.springframework.samples.shop.catalog.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StockOperationService {

	private static final Long MAIN_WAREHOUSE_ID = 1L;

	private final StockOperationRepository operationRepository;

	private final OperationItemRepository itemRepository;

	private final StockRepository stockRepository;

	private final ProductRepository productRepository;

	private final UserRepository userRepository;

	public StockOperationService(StockOperationRepository operationRepository, OperationItemRepository itemRepository,
			StockRepository stockRepository, ProductRepository productRepository, UserRepository userRepository) {
		this.operationRepository = operationRepository;
		this.itemRepository = itemRepository;
		this.stockRepository = stockRepository;
		this.productRepository = productRepository;
		this.userRepository = userRepository;
	}

	// Поступление товара
	@Transactional
	public void receiveProduct(Long productId, Integer quantity, String username, String note) {

		if (quantity == null || quantity <= 0) {
			throw new IllegalArgumentException("Количество должно быть больше нуля");
		}

		Product product = productRepository.findById(productId)
			.orElseThrow(() -> new IllegalArgumentException("Товар не найден"));

		User user = userRepository.findByUsername(username)
			.orElseThrow(() -> new IllegalArgumentException("Пользователь не найден"));

		StockOperation operation = new StockOperation();
		operation.setType("RECEIPT");
		operation.setUserId(user.getId());
		operation.setWarehouseId(MAIN_WAREHOUSE_ID);
		operation.setNote(note);
		operation = operationRepository.save(operation);

		OperationItem item = new OperationItem();
		item.setOperationId(operation.getId());
		item.setProductId(product.getId());
		item.setQuantity(quantity);
		item.setUnitPrice(product.getPrice() != null ? product.getPrice() : BigDecimal.ZERO);
		itemRepository.save(item);

		List<Stock> stocks = stockRepository.findByProductIdAndWarehouseId(productId, MAIN_WAREHOUSE_ID);

		Stock stock;

		if (stocks.isEmpty()) {
			stock = new Stock();
			stock.setProductId(productId);
			stock.setWarehouseId(MAIN_WAREHOUSE_ID);
			stock.setQuantity(quantity);
		}
		else {
			stock = stocks.get(0);
			stock.setQuantity(stock.getQuantity() + quantity);
		}

		stockRepository.save(stock);
	}

	// Отгрузка товара
	@Transactional
	public void shipProduct(Long productId, Integer quantity, String username, String note) {

		if (quantity == null || quantity <= 0) {
			throw new IllegalArgumentException("Количество для отгрузки должно быть больше нуля");
		}

		Product product = productRepository.findById(productId)
			.orElseThrow(() -> new IllegalArgumentException("Товар не найден"));

		User user = userRepository.findByUsername(username)
			.orElseThrow(() -> new IllegalArgumentException("Пользователь не найден"));

		List<Stock> stocks = stockRepository.findByProductIdAndWarehouseId(productId, MAIN_WAREHOUSE_ID);

		if (stocks.isEmpty()) {
			throw new IllegalArgumentException("На складе нет данного товара");
		}

		Stock stock = stocks.get(0);

		if (stock.getQuantity() == null || stock.getQuantity() < quantity) {
			throw new IllegalArgumentException(
					"Недостаточно товара на складе. Доступно: " + stock.getQuantity() + " шт.");
		}

		StockOperation operation = new StockOperation();
		operation.setType("SHIPMENT");
		operation.setUserId(user.getId());
		operation.setWarehouseId(MAIN_WAREHOUSE_ID);
		operation.setNote(note);
		operation = operationRepository.save(operation);

		OperationItem item = new OperationItem();
		item.setOperationId(operation.getId());
		item.setProductId(product.getId());
		item.setQuantity(quantity);
		item.setUnitPrice(product.getPrice() != null ? product.getPrice() : BigDecimal.ZERO);
		itemRepository.save(item);

		stock.setQuantity(stock.getQuantity() - quantity);
		stockRepository.save(stock);
	}

	// Инвентаризация товара
	@Transactional
	public void inventoryProduct(Long productId, Integer actualQuantity, String username, String note) {

		if (actualQuantity == null || actualQuantity < 0) {
			throw new IllegalArgumentException("Фактическое количество не может быть отрицательным");
		}

		Product product = productRepository.findById(productId)
			.orElseThrow(() -> new IllegalArgumentException("Товар не найден"));

		User user = userRepository.findByUsername(username)
			.orElseThrow(() -> new IllegalArgumentException("Пользователь не найден"));

		List<Stock> stocks = stockRepository.findByProductIdAndWarehouseId(productId, MAIN_WAREHOUSE_ID);

		Stock stock;

		if (stocks.isEmpty()) {
			stock = new Stock();
			stock.setProductId(productId);
			stock.setWarehouseId(MAIN_WAREHOUSE_ID);
		}
		else {
			stock = stocks.get(0);
		}

		// Устанавливаем фактический остаток
		stock.setQuantity(actualQuantity);

		StockOperation operation = new StockOperation();
		operation.setType("INVENTORY");
		operation.setUserId(user.getId());
		operation.setWarehouseId(MAIN_WAREHOUSE_ID);
		operation.setNote(note);
		operation = operationRepository.save(operation);

		OperationItem item = new OperationItem();
		item.setOperationId(operation.getId());
		item.setProductId(product.getId());
		item.setQuantity(actualQuantity);
		item.setUnitPrice(product.getPrice() != null ? product.getPrice() : BigDecimal.ZERO);
		itemRepository.save(item);

		stockRepository.save(stock);
	}

}