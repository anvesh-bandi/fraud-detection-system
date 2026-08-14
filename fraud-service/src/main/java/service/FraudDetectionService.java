package com.frauddetection.fraudservice.service;

import com.frauddetection.fraudservice.model.TransactionEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;

@Service
@Slf4j
public class FraudDetectionService {

    private static final BigDecimal HIGH_AMOUNT_THRESHOLD = new BigDecimal("1000.00");
    private static final BigDecimal VERY_HIGH_AMOUNT_THRESHOLD = new BigDecimal("5000.00");

    public String analyzeTransaction(TransactionEvent transaction) {
        log.info("Analyzing transaction: {}", transaction.getId());

        // Rule 1: Block very high amounts
        if (transaction.getAmount().compareTo(VERY_HIGH_AMOUNT_THRESHOLD) > 0) {
            log.warn("BLOCKED: Very high amount ${}", transaction.getAmount());
            return "BLOCKED";
        }

        // Rule 2: Flag suspicious categories
        if (isSuspiciousCategory(transaction.getMerchantCategory())) {
            log.warn("FLAGGED: Suspicious merchant category {}", transaction.getMerchantCategory());
            return "FLAGGED";
        }

        // Rule 3: Flag high amounts
        if (transaction.getAmount().compareTo(HIGH_AMOUNT_THRESHOLD) > 0) {
            log.warn("FLAGGED: High amount ${}", transaction.getAmount());
            return "FLAGGED";
        }

        log.info("APPROVED: Transaction {} is clean", transaction.getId());
        return "APPROVED";
    }

    private boolean isSuspiciousCategory(String category) {
        if (category == null) return false;
        return category.equalsIgnoreCase("GAMBLING") ||
                category.equalsIgnoreCase("CRYPTO") ||
                category.equalsIgnoreCase("WIRE_TRANSFER");
    }
}