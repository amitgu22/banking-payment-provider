package com.bank.consumer.config;

import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaConsumerConfig {
    // TODO: configure ConsumerFactory, ConcurrentKafkaListenerContainerFactory, Avro deserializer

    // ConsumerFactory configuration
    Properties props = new Properties();
    props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092
");
    props.put(ConsumerConfig.GROUP_ID_CONFIG, "payment-consumer-group");
    props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
    props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, KafkaAvroDeserializer.class);
    props.put(AbstractKafkaSchemaSerDeConfig.SCHEMA_REGISTRY_URL_CONFIG, "http://localhost:8081");
    props.put(KafkaAvroDeserializerConfig.SPECIFIC_AVRO_READER_CONFIG, true);
}
