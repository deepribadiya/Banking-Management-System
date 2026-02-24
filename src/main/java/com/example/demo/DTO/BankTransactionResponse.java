package com.example.demo.DTO;


import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BankTransactionResponse {

    private String accountType;
    private double amount;
    private String account;
    private LocalDateTime date;
}
