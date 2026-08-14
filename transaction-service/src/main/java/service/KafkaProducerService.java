package com.frauddetection.transactionservice;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class KafkaProducerService {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public void sendTransaction(String transactionJson) {
        kafkaTemplate.send("transactions", transactionJson);
        log.info("Sent transaction to Kafka: {}", transactionJson);
    }
}