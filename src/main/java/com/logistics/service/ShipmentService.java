package com.logistics.service;

import com.logistics.model.Product;
import com.logistics.model.Shipment;
import com.logistics.model.ShipmentManager;

public class ShipmentService {

	private final ShipmentManager shipmentManager;

	public ShipmentService(ShipmentManager shipmentManager) {
		this.shipmentManager = shipmentManager;
	}

	public void ship(Shipment shipment) {
		Product product = shipment.getProduct();
		product.decreaseStock(shipment.getQuantity());
		shipmentManager.addShipment(shipment);
	}
}
