package org.springframework.samples.shop.catalog.model;

import java.util.ArrayList;
import java.util.List;

public class Cart {

	private final List<Integer> items = new ArrayList<>();

	public void add(Integer bookId) {
		items.add(bookId);
	}

	public List<Integer> getItems() {
		return items;
	}

	public void clear() {
		items.clear();
	}

}