package com.frauddetection.transactionservice.model;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

    @Entity
    @Table(name = "transactions")
    @Data
    public class Transaction {

        @Id
        @GeneratedValue(strategy = GenerationType.UUID)
        private String id;

        private String cardNumber;
        private String merchantName;
        private String merchantCategory;
        private BigDecimal amount;
        private String currency;
        private String location;
        private LocalDateTime timestamp;
        private String status; // PENDING, APPROVED, FLAGGED, BLOCKED

        @PrePersist
        public void prePersist() {
            this.timestamp = LocalDateTime.now();
            this.status = "PENDING";
        }
    }
