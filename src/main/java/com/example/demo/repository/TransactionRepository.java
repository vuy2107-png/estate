package com.example.demo.repository;

import com.example.demo.entity.ServiceType;
import com.example.demo.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    boolean existsByTransactionCode(String transactionCode);

    @Query("SELECT t FROM Transaction t WHERE " +
           "(:customerName IS NULL OR :customerName = '' OR t.customer.name LIKE %:customerName%) AND " +
           "(:serviceType IS NULL OR t.serviceType = :serviceType)")
    List<Transaction> searchTransactions(
            @Param("customerName") String customerName,
            @Param("serviceType") ServiceType serviceType
    );
}
