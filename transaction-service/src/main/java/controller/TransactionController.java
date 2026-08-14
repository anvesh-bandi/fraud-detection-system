package com.frauddetection.transactionservice.controller;

import com.frauddetection.transactionservice.model.Transaction;
import com.frauddetection.transactionservice.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
public class    TransactionController {

    private final TransactionService transactionService;

    @PostMapping
    public ResponseEntity<Transaction> createTransaction(@RequestBody Transaction transaction) {
        return ResponseEntity.ok(transactionService.createTransaction(transaction));
    }

    @GetMapping
    public ResponseEntity<List<Transaction>> getAllTransactions() {
        return ResponseEntity.ok(transactionService.getAllTransactions());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Transaction> getTransactionById(@PathVariable String id) {
        return ResponseEntity.ok(transactionService.getTransactionById(id));
    }

    @GetMapping("/card/{cardNumber}")
    public ResponseEntity<List<Transaction>> getByCard(@PathVariable String cardNumber) {
        return ResponseEntity.ok(transactionService.getTransactionsByCard(cardNumber));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Transaction> updateStatus(@PathVariable String id, @RequestParam String status) {
        return ResponseEntity.ok(transactionService.updateStatus(id, status));
    }
}
