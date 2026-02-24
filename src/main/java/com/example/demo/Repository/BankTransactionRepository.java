package com.example.demo.Repository;


import com.example.demo.Model.BankTransaction;
import jakarta.transaction.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BankTransactionRepository extends JpaRepository<BankTransaction, Long> {

    List<BankTransaction> findByFromAccountNumber(String accountNumber);

    List<BankTransaction> findByToAccountNumber(String accountNumber);

    List<BankTransaction> findByFromAccountNumberOrToAccountNumber(String fromAccountNumber, String toAccountNumber);

    List<BankTransaction> findAll();
}
