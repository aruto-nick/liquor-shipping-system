package com.logistics.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProductManager {

	private ArrayList<Product> products;
	
	public ProductManager() {
		this.products = new ArrayList<>();
	}
	
	public void addProduct(Product product) {
		this.products.add(product);
	}
	
	public List<Product> getProducts(){
		List<Product> copiedProducts = new ArrayList<>(products);
		return Collections.unmodifiableList(copiedProducts);
	}
}
