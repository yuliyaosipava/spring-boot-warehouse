package org.springframework.samples.shop.catalog.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.samples.shop.catalog.model.Brand;

@Repository
public interface BrandRepository extends JpaRepository<Brand, Long> {

	List<Brand> findByNameContainingIgnoreCase(String name);

}