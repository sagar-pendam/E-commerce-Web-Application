package com.ecommerce.inventoryService.inventory.events;



import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;



@Data
@NoArgsConstructor
@AllArgsConstructor
public class InventoryEvent {
    private Long orderId;
    private String productCode;
    private Integer quantity;
    private String status;
}
