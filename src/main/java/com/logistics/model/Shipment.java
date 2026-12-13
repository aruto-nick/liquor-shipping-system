package com.logistics.model;

public class Shipment {

	private final Product product;
	private final int quantity;

	public Shipment(Product product, int quantity) {
		this.product = product;
		this.quantity = quantity;
	}

	public Product getProduct() {
		return product;
	}

	public int getQuantity() {
		return quantity;
	}
}
