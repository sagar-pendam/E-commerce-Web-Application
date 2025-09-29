package com.ecommerce.inventoryService.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.inventoryService.model.Inventory;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {
	 Optional<Inventory> findByProductCode(String productCode);
}
