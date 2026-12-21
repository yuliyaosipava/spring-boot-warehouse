package org.springframework.samples.shop.catalog.service;

import org.springframework.samples.shop.catalog.model.Brand;
import org.springframework.samples.shop.catalog.repository.BrandRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class BrandService {

	private final BrandRepository brandRepository;

	public BrandService(BrandRepository brandRepository) {
		this.brandRepository = brandRepository;
	}

	@Transactional(readOnly = true)
	public List<Brand> findAll() {
		return brandRepository.findAll();
	}

	@Transactional(readOnly = true)
	public Optional<Brand> findById(Long id) {
		return brandRepository.findById(id);
	}

	@Transactional
	public Brand save(Brand brand) {
		return brandRepository.save(brand);
	}

	@Transactional
	public void deleteById(Long id) {
		brandRepository.deleteById(id);
	}

	@Transactional(readOnly = true)
	public List<Brand> searchByName(String name) {

		if (name == null || name.isBlank()) {
			return brandRepository.findAll();
		}

		return brandRepository.findByNameContainingIgnoreCase(name);
	}

}