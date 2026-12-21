
package org.springframework.samples.shop.catalog.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.samples.shop.catalog.model.OperationItem;

public interface OperationItemRepository extends JpaRepository<OperationItem, Long> {

}