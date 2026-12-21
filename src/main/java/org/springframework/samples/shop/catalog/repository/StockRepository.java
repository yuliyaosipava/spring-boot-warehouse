
package org.springframework.samples.shop.catalog.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.samples.shop.catalog.model.Stock;
import org.springframework.stereotype.Repository;

@Repository
public interface StockRepository extends JpaRepository<Stock, Long> {

	List<Stock> findByProductId(Long productId);

	List<Stock> findByWarehouseId(Long warehouseId);

	List<Stock> findByProductIdAndWarehouseId(Long productId, Long warehouseId);

}