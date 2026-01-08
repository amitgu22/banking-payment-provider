package com.bank.consumer.listener;

import org.springframework.stereotype.Component;

@Component
public class PaymentListener {
    // TODO: implement @KafkaListener to receive PaymentEvent messages

    @KafkaListener(topics = "payment-events", groupId = "payment-consumer-group")
    public void listenPaymentEvent(PaymentEvent paymentEvent) {
        // TODO: process the received PaymentEvent
        System.out.println("Received PaymentEvent: " + paymentEvent);
        paymentService.processPayment(paymentEvent);
        
    }
}
