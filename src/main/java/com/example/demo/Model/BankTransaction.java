package com.example.demo.Model;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BankTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String transactionType; // DEPOSIT  WITHDRAW  TRANSFER

    private double amount;

    private String fromAccountNumber;

    private String toAccountNumber;

    private LocalDateTime transactionDate;




}
