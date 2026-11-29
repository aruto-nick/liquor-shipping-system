package com.logistics.model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

public class ProductManagerTest {
	
	@Test
	void returnsRegisteredProduct() {
		ProductManager manager = new ProductManager();
		Product beer = new Product("ビール",500,10);
		
		manager.addProduct(beer);
		List<Product> products = manager.getProducts();
		
		//テスト「商品リストは1件か」「その1件はビールか」
		assertEquals(1, products.size());
		assertSame(beer, products.get(0));
	}

	@Test
	void returnsEmptyListWhenNoProductsAreRegistered() {
		ProductManager manager = new ProductManager();

		//テスト「商品リスト内は空か？」
		assertTrue(manager.getProducts().isEmpty());
	}

}
