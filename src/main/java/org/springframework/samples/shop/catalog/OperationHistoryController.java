
package org.springframework.samples.shop.catalog;

import org.springframework.samples.shop.catalog.repository.StockOperationRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class OperationHistoryController {

	private final StockOperationRepository operationRepository;

	public OperationHistoryController(StockOperationRepository operationRepository) {
		this.operationRepository = operationRepository;
	}

	@GetMapping("/operations")
	@PreAuthorize("hasAnyRole('ADMIN', 'WAREHOUSE_OPERATOR')")
	public String operationHistory(Model model) {

		model.addAttribute("operations", operationRepository.findAllByOrderByOperationDateDesc());

		model.addAttribute("menu", "operations");

		return "operations/history";
	}

}