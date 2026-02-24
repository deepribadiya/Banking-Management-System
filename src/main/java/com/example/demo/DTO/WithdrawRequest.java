package com.example.demo.DTO;


import lombok.Data;

@Data
public class WithdrawRequest {

    private String accountNumber;
    private double amount;
}
