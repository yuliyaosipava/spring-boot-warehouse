package org.springframework.samples.shop.catalog.service;

import org.springframework.samples.shop.catalog.model.Category;
import org.springframework.samples.shop.catalog.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {

	private final CategoryRepository categoryRepository;

	public CategoryService(CategoryRepository categoryRepository) {
		this.categoryRepository = categoryRepository;
	}

	@Transactional(readOnly = true)
	public List<Category> findAll() {
		return categoryRepository.findAll();
	}

	@Transactional(readOnly = true)
	public Optional<Category> findById(Long id) {
		return categoryRepository.findById(id);
	}

	@Transactional
	public Category save(Category category) {
		return categoryRepository.save(category);
	}

	@Transactional
	public void deleteById(Long id) {
		categoryRepository.deleteById(id);
	}

	@Transactional(readOnly = true)
	public List<Category> searchByName(String name) {

		if (name == null || name.isBlank()) {
			return categoryRepository.findAll();
		}

		return categoryRepository.findByNameContainingIgnoreCase(name);
	}

}