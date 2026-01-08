package com.bank.producer.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.ResponseEntity;
import com.bank.producer.service.PaymentProducer;
import com.bank.producer.model.PaymentRequest;

@RestController
public class PaymentController {
    // TODO: add endpoints that accept payment requests and call PaymentProducer
    
    @Autowired
    private PaymentProducer paymentProducer;

    // Example endpoint
    @PostMapping("/payments")
    public ResponseEntity<String> createPayment(@RequestBody PaymentRequest paymentRequest) {
        paymentProducer.sendPaymentEvent(paymentRequest);
        return ResponseEntity.ok("Payment event sent");

    }
}
