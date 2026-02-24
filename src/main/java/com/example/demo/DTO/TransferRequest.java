package com.example.demo.DTO;

import lombok.Data;

@Data
public class TransferRequest {

    private String fromAccountNumber;
    private String toAccountNumber;
    private double amount;
}
