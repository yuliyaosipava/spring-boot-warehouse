package org.springframework.samples.shop.catalog.service;

import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Service;

@Service
public class CartService {

	private static final String CART_KEY = "cart";

	@SuppressWarnings("unchecked")
	public List<Long> getCart(HttpSession session) {

		List<Long> cart = (List<Long>) session.getAttribute(CART_KEY);

		if (cart == null) {
			cart = new ArrayList<>();
			session.setAttribute(CART_KEY, cart);
		}

		return cart;
	}

	public void addToCart(Long productId, HttpSession session) {
		getCart(session).add(productId);
	}

	public void clearCart(HttpSession session) {
		session.removeAttribute(CART_KEY);
	}

}