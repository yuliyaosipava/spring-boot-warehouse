
package org.springframework.samples.shop.catalog.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.samples.shop.catalog.model.StockOperation;

public interface StockOperationRepository extends JpaRepository<StockOperation, Long> {

	List<StockOperation> findAllByOrderByOperationDateDesc();

}