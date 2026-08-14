package com.frauddetection.transactionservice.repository;

import com.frauddetection.transactionservice.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, String> {

    List<Transaction> findByCardNumber(String cardNumber);
    List<Transaction> findByStatus(String status);
    List<Transaction> findByMerchantCategory(String merchantCategory);
}

