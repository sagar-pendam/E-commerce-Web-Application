package com.ecommerce.payment.kafka;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.ecommerce.payment.events.RefundEvent;
import com.ecommerce.payment.service.PaymentService;

@Service
public class RefundEventConsumer {

    @Autowired
    private PaymentService paymentService; // your payment handling service

    @KafkaListener(topics = "refund-events", groupId = "payment-group")
    public void handleRefundEvent(RefundEvent event) {
        System.out.println("💸 Received RefundEvent: " + event);

        // Call service layer to handle refund logic
        paymentService.refundPayment(event.getOrderId(), event.getAmount());
    }
}
