
package org.springframework.samples.shop.catalog.service;

import java.util.List;
import java.util.Optional;

import org.springframework.samples.shop.catalog.model.Product;
import org.springframework.samples.shop.catalog.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductService {

	private final ProductRepository productRepository;

	public ProductService(ProductRepository productRepository) {
		this.productRepository = productRepository;
	}

	@Transactional(readOnly = true)
	public List<Product> findAll() {
		return productRepository.findAll();
	}

	@Transactional(readOnly = true)
	public List<Product> findPromotionalProducts() {
		return productRepository.findByPromotionTrue();
	}

	@Transactional(readOnly = true)
	public List<Product> findByCategory(String category) {
		return productRepository.findByCategoryIgnoreCase(category);
	}

	@Transactional(readOnly = true)
	public List<Product> findByBrand(String brand) {
		return productRepository.findByBrandIgnoreCase(brand);
	}

	@Transactional(readOnly = true)
	public Optional<Product> findById(Long id) {
		return productRepository.findById(id);
	}

	@Transactional(readOnly = true)
	public Optional<Product> findByArticle(String article) {
		return productRepository.findByArticle(article);
	}

	@Transactional
	public Product save(Product product) {
		if (product.getArticle() == null || product.getArticle().isBlank()) {
			throw new IllegalArgumentException("������� ������ ����������");
		}

		if (product.getName() == null || product.getName().isBlank()) {
			throw new IllegalArgumentException("�������� ������ �����������");
		}

		if (product.getPrice() == null || product.getPrice().signum() < 0) {
			throw new IllegalArgumentException("���� �� ����� ���� �������������");
		}

		Optional<Product> existingProduct = productRepository.findByArticle(product.getArticle());

		if (existingProduct.isPresent() && !existingProduct.get().getId().equals(product.getId())) {
			throw new IllegalArgumentException("����� � ����� ��������� ��� ����������");
		}

		return productRepository.save(product);
	}

	@Transactional
	public void deleteById(Long id) {
		productRepository.deleteById(id);
	}

	@Transactional(readOnly = true)
	public List<Product> searchByName(String name) {
		if (name == null || name.isBlank()) {
			return productRepository.findAll();
		}

		return productRepository.findByNameContainingIgnoreCase(name);
	}

	@Transactional(readOnly = true)
	public List<Product> searchByArticle(String article) {
		if (article == null || article.isBlank()) {
			return productRepository.findAll();
		}

		return productRepository.findByArticleContainingIgnoreCase(article);
	}

}
