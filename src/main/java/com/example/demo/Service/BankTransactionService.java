package com.example.demo.Service;

import com.example.demo.Model.Account;
import com.example.demo.Model.BankTransaction;
import com.example.demo.Repository.AccountRepository;
import com.example.demo.Repository.BankTransactionRepository;
import jakarta.transaction.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BankTransactionService {

    @Autowired
    private BankTransactionRepository bankTransactionRepository;

    @Autowired
    private AccountRepository accountRepository;


    public BankTransaction deposit(String accountNumber, double amount) {

        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("account not found"));

        account.setBalance(account.getBalance() + amount);
        accountRepository.save(account);

        BankTransaction transaction = BankTransaction.builder()
                .transactionType("DEPOSIT")
                .amount(amount)
                .toAccountNumber(accountNumber)
                .transactionDate(LocalDateTime.now())
                .build();

        return bankTransactionRepository.save(transaction);
    }

    public BankTransaction withdraw(String accountNumber , double amount){
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("account not found"));

        account.setBalance(account.getBalance() - amount);
        accountRepository.save(account);

        BankTransaction transaction = BankTransaction.builder()
                .transactionType("WITHDRAW")
                .amount(amount)
                .toAccountNumber(accountNumber)
                .transactionDate(LocalDateTime.now())
                .build();

        return bankTransactionRepository.save(transaction);
    }


    public BankTransaction transaction(String fromAccountNumber , String toAccountNumber , double amount){

        Account sender = accountRepository.findByAccountNumber(fromAccountNumber)
                .orElseThrow(() -> new RuntimeException("sender account not found"));

        Account recevier = accountRepository.findByAccountNumber(toAccountNumber)
                .orElseThrow(() -> new RuntimeException("recevier account not found"));


        if (sender.getBalance() < amount) {
            throw new RuntimeException("not balance");

        }
            sender.setBalance(sender.getBalance() - amount);
            recevier.setBalance(sender.getBalance() + amount);

            accountRepository.save(sender);
            accountRepository.save(recevier);

            BankTransaction transaction = BankTransaction.builder()
                    .transactionType("TRANSFER")
                    .amount(amount)
                    .fromAccountNumber(fromAccountNumber)
                    .toAccountNumber(toAccountNumber)
                    .transactionDate(LocalDateTime.now())
                    .build();

            return bankTransactionRepository.save(transaction);
    }

    public List<BankTransaction> getallHistory() {

        return bankTransactionRepository.findAll();
    }

    public List<BankTransaction> getHistory(String accountNumber){

        return bankTransactionRepository.findByFromAccountNumberOrToAccountNumber(accountNumber , accountNumber);
    }



}
