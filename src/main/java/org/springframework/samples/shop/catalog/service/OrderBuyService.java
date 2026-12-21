
package org.springframework.samples.shop.catalog.service;

import java.util.List;

import org.springframework.samples.shop.catalog.model.Order;
import org.springframework.stereotype.Service;

@Service
public class OrderBuyService {

	/**
	 * Покупка отдельного товара отключена. Для изменения остатков используются складские
	 * операции.
	 */
	public Order createSingleProductOrder(Long productId, String orderType, String paymentMethod, String name,
			String email, String address, String username) {

		throw new UnsupportedOperationException("Покупка товаров отключена. Используйте складские операции.");
	}

	/**
	 * Оформление заказа из корзины отключено.
	 */
	public Order createOrder(List<Long> cartItems, String username, String orderType, String paymentMethod,
			String address) {

		throw new UnsupportedOperationException("Оформление заказов отключено. Используйте складские операции.");
	}

}