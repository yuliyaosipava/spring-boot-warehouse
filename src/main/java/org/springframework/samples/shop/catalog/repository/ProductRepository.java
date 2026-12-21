
package org.springframework.samples.shop.catalog.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import org.springframework.samples.shop.catalog.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

	List<Product> findByNameContainingIgnoreCase(String name);

	List<Product> findByArticleContainingIgnoreCase(String article);

	List<Product> findByCategoryIgnoreCase(String category);

	List<Product> findByBrandIgnoreCase(String brand);

	List<Product> findByPromotionTrue();

	Optional<Product> findByArticle(String article);

	boolean existsByArticle(String article);

}
