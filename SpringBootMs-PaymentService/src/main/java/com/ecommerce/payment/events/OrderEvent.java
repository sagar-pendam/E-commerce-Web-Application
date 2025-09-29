package com.ecommerce.payment.events;

import com.ecommerce.payment.enums.OrderStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderEvent {
    private Long orderId;
    private String productCode;
    private Integer quantity;
    private Double amount;
//    private OrderStatus status;  // use enum instead of String
    private String status;
}
