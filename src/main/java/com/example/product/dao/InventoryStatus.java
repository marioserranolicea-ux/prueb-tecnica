package com.example.product.dao;

public enum InventoryStatus {

	IN_STOCK("In Stock"),
	OUT_OF_STOCK("Out of Stock"),
	UNAVAILABLE("Unavailable");
	
	private final String displayValue;
	
	InventoryStatus(String displayValue) {
		this.displayValue = displayValue;
	}
	
	public String getDisplayValue() {
		return displayValue;
	}
	
}
