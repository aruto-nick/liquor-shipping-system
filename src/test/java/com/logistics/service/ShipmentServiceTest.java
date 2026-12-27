package com.logistics.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import com.logistics.model.Product;
import com.logistics.model.Shipment;
import com.logistics.model.ShipmentManager;

class ShipmentServiceTest {

	private final ShipmentManager shipmentManager = new ShipmentManager();
	private final ShipmentService shipmentService = new ShipmentService(shipmentManager);
	private final Product beer = new Product("ビール", 500, 10);

	@Test
	void decreasesStockByShipmentQuantity() {
		shipmentService.ship(new Shipment(beer, 3));

		assertEquals(7, beer.getStock());
	}

	@Test
	void allowsShippingAllAvailableStock() {
		shipmentService.ship(new Shipment(beer, 10));

		assertEquals(0, beer.getStock());
	}

	@Test
	void rejectsShipmentExceedingStockWithoutChangingStock() {
		Shipment shipment = new Shipment(beer, 11);

		assertThrows(IllegalArgumentException.class, () -> shipmentService.ship(shipment));
		assertEquals(10, beer.getStock());
	}
}
