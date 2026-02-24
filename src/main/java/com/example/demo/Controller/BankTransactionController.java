package com.example.demo.Controller;


import com.example.demo.DTO.BankTransactionResponse;
import com.example.demo.DTO.DepositRequest;
import com.example.demo.DTO.TransferRequest;
import com.example.demo.DTO.WithdrawRequest;
import com.example.demo.Model.BankTransaction;
import com.example.demo.Service.BankTransactionService;
import jakarta.transaction.Transaction;
import jdk.dynalink.linker.LinkerServices;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/transactions")
@RequiredArgsConstructor
public class BankTransactionController {

    @Autowired
    private BankTransactionService bankTransactionService;


    @PostMapping("/deposit")
    public ResponseEntity<?> deposit(@RequestBody DepositRequest depositRequest) {

        BankTransaction transaction = bankTransactionService.deposit(
                depositRequest.getAccountNumber(),
                depositRequest.getAmount()
        );

        return ResponseEntity.ok(transaction);
    }

    @PostMapping("/withdraw")
    public ResponseEntity<?> withdraw(@RequestBody WithdrawRequest withdrawRequest){

        BankTransaction transaction = bankTransactionService.withdraw(
                withdrawRequest.getAccountNumber(),
                withdrawRequest.getAmount()
        );
        return ResponseEntity.ok(transaction);

    }

    @PostMapping("/transfer")
    public BankTransaction transaction(@RequestBody TransferRequest transferRequest){

        return bankTransactionService.transaction(
                transferRequest.getFromAccountNumber(),
                transferRequest.getToAccountNumber(),
                transferRequest.getAmount()
        );
    }

    @GetMapping("/allhistory")
    public List<BankTransaction> getallHistory() {

        return bankTransactionService.getallHistory();
    }

    @GetMapping("/history/{accountNumber}")
    public List<BankTransaction> getHistory(@PathVariable String accountNumber) {

        return bankTransactionService.getHistory(accountNumber);
    }

}
