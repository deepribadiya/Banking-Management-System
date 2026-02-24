package com.example.demo.DTO;


import lombok.Data;

@Data
public class DepositRequest {

    private String accountNumber;
    private double amount;

}
