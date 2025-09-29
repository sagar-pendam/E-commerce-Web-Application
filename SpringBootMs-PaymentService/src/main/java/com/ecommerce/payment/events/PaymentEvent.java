package com.ecommerce.payment.events;

import com.ecommerce.payment.enums.PaymentStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;



@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentEvent {
    private Long orderId;
    private Double amount;
//    private PaymentStatus status;
    private String status;
}
