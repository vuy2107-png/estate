package com.example.demo.service;

import com.example.demo.entity.ServiceType;
import com.example.demo.entity.Transaction;

import java.util.List;

public interface TransactionService {
    List<Transaction> findAll();
    Transaction findById(Long id);
    Transaction save(Transaction transaction);
    void deleteById(Long id);
    boolean existsByTransactionCode(String transactionCode);
    List<Transaction> search(String customerName, ServiceType serviceType);
}
