# kafka-banking-platform

Lightweight scaffold for a Kafka-based banking payment platform.

Structure:

- docker/
  - docker-compose.yml  # ZooKeeper, Kafka, Schema Registry
- common/
  - avro/payment-event.avsc  # Avro schema for PaymentEvent
- payment-producer/
  - src/main/java/com/bank/producer/
    - controller/PaymentController.java
    - service/PaymentProducer.java
    - config/KafkaProducerConfig.java
    - PaymentProducerApplication.java
  - application.yml
- payment-consumer/
  - src/main/java/com/bank/consumer/
    - listener/PaymentListener.java
    - service/PaymentService.java
    - repository/PaymentRepository.java
    - entity/PaymentEntity.java
    - config/KafkaConsumerConfig.java
    - PaymentConsumerApplication.java
  - application.yml

Next steps:
- Implement Kafka config beans and Avro (de)serialization
- Implement REST endpoints to produce payments and listeners to consume them
- Add build files (Maven/Gradle) and CI as needed
