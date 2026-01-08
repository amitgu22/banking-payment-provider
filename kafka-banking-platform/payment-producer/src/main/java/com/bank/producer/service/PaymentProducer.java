package com.bank.producer.service;

public class PaymentProducer {
    // TODO: implement Kafka producer logic to send PaymentEvent messages

    private KafkaTemplate<String, PaymentEvent> kafkaTemplate;

    public PaymentProducer(KafkaTemplate<String, PaymentEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendPaymentEvent(PaymentRequest paymentRequest) {
        PaymentEvent paymentEvent = new PaymentEvent(
                paymentRequest.getPaymentId(),
                paymentRequest.getAmount(),
                paymentRequest.getCurrency(),
                paymentRequest.getAccountId()
        );
        kafkaTemplate.send("payment-events", paymentRequest.getAccountId(), paymentEvent);
    }
}