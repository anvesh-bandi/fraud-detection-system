package com.frauddetection.fraudservice.consumer;

import com.frauddetection.fraudservice.model.TransactionEvent;
import com.frauddetection.fraudservice.service.FraudDetectionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
@Slf4j
public class TransactionConsumer {

    private final FraudDetectionService fraudDetectionService;
    private final RestTemplate restTemplate;

    @KafkaListener(topics = "transactions", groupId = "fraud-detection-group")
    public void consumeTransaction(String message) {
        log.info("Received transaction: {}", message);
        try {
            TransactionEvent event = parseTransaction(message);
            String result = fraudDetectionService.analyzeTransaction(event);
            log.info("Fraud analysis result for {}: {}", event.getId(), result);
            updateTransactionStatus(event.getId(), result);
        } catch (Exception e) {
            log.error("Error analyzing transaction: {}", e.getMessage());
        }
    }

    private void updateTransactionStatus(String id, String status) {
        try {
            String url = "http://localhost:8081/api/v1/transactions/" + id + "/status?status=" + status;
            restTemplate.put(url, null);
            log.info("Updated transaction {} status to {}", id, status);
        } catch (Exception e) {
            log.error("Failed to update status: {}", e.getMessage());
        }
    }

    private TransactionEvent parseTransaction(String json) {
        TransactionEvent event = new TransactionEvent();
        event.setId(extractField(json, "id"));
        event.setCardNumber(extractField(json, "cardNumber"));
        event.setMerchantName(extractField(json, "merchantName"));
        event.setMerchantCategory(extractField(json, "merchantCategory"));
        event.setLocation(extractField(json, "location"));
        event.setStatus(extractField(json, "status"));
        String amountStr = extractField(json, "amount");
        if (amountStr != null) {
            event.setAmount(new java.math.BigDecimal(amountStr));
        }
        return event;
    }

    private String extractField(String json, String field) {
        String key = "\"" + field + "\":";
        int start = json.indexOf(key);
        if (start == -1) return null;
        start += key.length();
        if (json.charAt(start) == '"') {
            start++;
            int end = json.indexOf('"', start);
            return json.substring(start, end);
        } else {
            int end = json.indexOf(',', start);
            if (end == -1) end = json.indexOf('}', start);
            return json.substring(start, end).trim();
        }
    }
}