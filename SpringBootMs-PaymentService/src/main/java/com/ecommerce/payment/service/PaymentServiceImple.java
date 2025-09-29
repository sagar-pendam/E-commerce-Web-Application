package com.ecommerce.payment.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.ecommerce.payment.dto.PaymentResponse;
import com.ecommerce.payment.events.PaymentEvent;
import com.ecommerce.payment.model.Payment;
import com.ecommerce.payment.repository.PaymentRepository;

@Service
public class PaymentServiceImple implements PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private KafkaTemplate<String, PaymentEvent> kafkaTemplate;

    public PaymentResponse processPayment(Long orderId, Double amount) {
        // 1. Save to DB
        Payment payment = new Payment();
        payment.setOrderId(orderId);
        payment.setAmount(amount);

        // ✅ Use plain String instead of enum
        String status = amount > 1000 ? "FAILED" : "SUCCESS";
        payment.setStatus(status);

        payment = paymentRepository.save(payment);

        // 2. Publish Kafka event
        PaymentEvent event = new PaymentEvent(orderId, amount, status);
        kafkaTemplate.send("payment-events", event);

        // 3. Return response DTO
        return new PaymentResponse(
                payment.getOrderId(),
                payment.getAmount(),
                payment.getStatus()
        );
    }

    public PaymentResponse getPaymentByOrder(Long orderId) {
        return paymentRepository.findByOrderId(orderId)
                .map(payment -> new PaymentResponse(
                        payment.getOrderId(),
                        payment.getAmount(),
                        payment.getStatus()))
                .orElse(null);
    }
    
    @Override
    public void refundPayment(Long orderId, Double amount) {
        System.out.println("✅ Refunding ₹" + amount + " for order " + orderId);
        // Here you can also update DB status to "REFUNDED"
    }
}
