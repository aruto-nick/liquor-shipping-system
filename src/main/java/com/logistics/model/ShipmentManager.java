package com.logistics.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ShipmentManager {

	private final List<Shipment> shipments;

	public ShipmentManager() {
		this.shipments = new ArrayList<>();
	}

	public void addShipment(Shipment shipment) {
		this.shipments.add(shipment);
	}

	public List<Shipment> getShipments() {
		List<Shipment> copiedShipments = new ArrayList<>(shipments);
		return Collections.unmodifiableList(copiedShipments);
	}
}
