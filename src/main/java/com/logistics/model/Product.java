package com.logistics.model;

public class Product {
	
	//商品名・価格・在庫数を保持するフィールド
	private String name;
	private int price;
	private int stock;

	//コンストラクタ
	public Product(String name, int price, int stock) {
		this.name = name;
		this.price = price;
		this.stock = stock;
	}
	
	public static void main (String[] args) {
		Product p1 = new Product("ビール", 500, 10);
		System.out.println(p1.getName() + p1.getPrice() +"円の残り在庫数は" + p1.getStock());
	}
	
	//getter
	public String getName() {
		return name;
	}
	public int getPrice() {
		return price;
	}
	public int getStock() {
		return stock;
	}
	
	//setter
	public void setName(String name) {
		this.name = name;
	}
	
	public void setPrice(int price) {
		this.price = price;
	}
	
	public void setStock(int stock) {
		this.stock = stock;
	}
	
	public void decreaseStock(int quantity) {
	    if (quantity <= 0) {
	        throw new IllegalArgumentException("出荷数量は1以上である必要があります");
	    }

	    if (quantity > this.stock) {
	        throw new IllegalArgumentException("出荷数量が在庫数を超えています");
	    }

	    this.stock -= quantity;
	}

}