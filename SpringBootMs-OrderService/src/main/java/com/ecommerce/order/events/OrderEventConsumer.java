package com.ecommerce.order.events;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.ecommerce.order.model.Order;
import com.ecommerce.order.service.IOrderServiceMgmt;

@Service
public class OrderEventConsumer {

    @Autowired
    private IOrderServiceMgmt orderService;

    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    @KafkaListener(topics = "inventory-response-events", groupId = "order-group")
    public void handleInventoryResponse(InventoryEvent event) {
        Order order = orderService.findOrderById(event.getOrderId());

        if ("INVENTORY_CONFIRMED".equals(event.getStatus())) {
            order.setStatus("COMPLETED");
        } else if ("OUT_OF_STOCK".equals(event.getStatus())) {
            order.setStatus("CANCELLED");

            // 🔄 Trigger refund event
            RefundEvent refundEvent = new RefundEvent(order.getId(), order.getAmount());
            kafkaTemplate.send("refund-events", refundEvent);
            System.out.println("💸 RefundEvent published for order " + order.getId());
        } else {
            order.setStatus("PENDING");
        }

        orderService.createOrder(order); // save updated order
        System.out.println("📦 Order ID " + order.getId() + " status updated to " + order.getStatus());
    }
}
