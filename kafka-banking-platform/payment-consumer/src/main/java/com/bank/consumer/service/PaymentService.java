package com.bank.consumer.service;

public class PaymentService {
    // TODO: business logic for processing received PaymentEvent messages
    public void processPayment(PaymentEvent paymentEvent) {
        // e.g., convert PaymentEvent to PaymentEntity and save using PaymentRepository
        PaymentEntity paymentEntity = convertToPaymentEntity(paymentEvent);
        paymentRepository.save(paymentEntity);
    }

    private PaymentEntity convertToPaymentEntity(PaymentEvent paymentEvent) {
        // Conversion logic here
        return new PaymentEntity(
                paymentEvent.getPaymentId(),
                paymentEvent.getAmount(),
                paymentEvent.getCurrency(),
                paymentEvent.getAccountId()
        );
    }
}
