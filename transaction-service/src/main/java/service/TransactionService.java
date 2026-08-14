package com.frauddetection.transactionservice.service;

import com.frauddetection.transactionservice.KafkaProducerService;
import com.frauddetection.transactionservice.model.Transaction;
import com.frauddetection.transactionservice.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final KafkaProducerService kafkaProducerService;

    public Transaction createTransaction(Transaction transaction) {
        Transaction saved = transactionRepository.save(transaction);
        String json = String.format(
                "{\"id\":\"%s\",\"cardNumber\":\"%s\",\"merchantName\":\"%s\",\"merchantCategory\":\"%s\",\"amount\":%s,\"currency\":\"%s\",\"location\":\"%s\",\"status\":\"%s\"}",
                saved.getId(), saved.getCardNumber(), saved.getMerchantName(),
                saved.getMerchantCategory(), saved.getAmount(), saved.getCurrency(),
                saved.getLocation(), saved.getStatus()
        );
        kafkaProducerService.sendTransaction(json);
        return saved;
    }

    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    public Transaction getTransactionById(String id) {
        return transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found: " + id));
    }

    public List<Transaction> getTransactionsByCard(String cardNumber) {
        return transactionRepository.findByCardNumber(cardNumber);
    }

    public Transaction updateStatus(String id, String status) {
        Transaction transaction = getTransactionById(id);
        transaction.setStatus(status);
        return transactionRepository.save(transaction);
    }
}