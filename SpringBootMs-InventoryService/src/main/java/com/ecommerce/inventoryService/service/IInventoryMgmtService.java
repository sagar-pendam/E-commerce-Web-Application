package com.ecommerce.inventoryService.service;

public interface IInventoryMgmtService {

	public boolean isInStock(String productCode, int quantity);
	public boolean reserveProduct(String productCode, int quantity);
}
