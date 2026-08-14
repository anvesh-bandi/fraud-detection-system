package com.frauddetection.fraudservice.model;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class TransactionEvent {
    private String id;
    private String cardNumber;
    private String merchantName;
    private String merchantCategory;
    private BigDecimal amount;
    private String currency;
    private String location;
    private String status;
}
