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
	
	@Test
	void returnsOnlyProductsWithExactName() {
		ProductManager manager = new ProductManager();
		Product beer = new Product("ビール", 500, 10);
		Product blackBeer = new Product("黒ビール", 600, 5);
		manager.addProduct(beer);
		manager.addProduct(blackBeer);
		
		List<Product> matchingProducts = manager.findProductsByName("ビール");
		
		//テスト：商品名を検索
		assertEquals(1, matchingProducts.size());
		assertSame(beer, matchingProducts.get(0));
	}

}
