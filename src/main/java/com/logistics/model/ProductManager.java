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

	//入力した商品名とリストの商品名が一致した場合、リストに格納して呼び出し元に返すメソッド
	public List<Product> findProductsByName(String name){
		List<Product> matchingProducts = new ArrayList<>();	
		for (Product product : products) {
			if(name.equals(product.getName())) {
				matchingProducts.add(product);
			}
		}
		return matchingProducts;
	}
}
