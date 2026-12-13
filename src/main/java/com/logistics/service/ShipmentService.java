package com.logistics.service;

import com.logistics.model.Product;
import com.logistics.model.Shipment;

public class ShipmentService {

	public void ship(Shipment shipment) {
		Product product = shipment.getProduct();
		product.decreaseStock(shipment.getQuantity());
	}
}
