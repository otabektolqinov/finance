package com.example.finance.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransactionResponseDto {

    private Integer id;
    private Integer userId;
    private Double amount;
    private String transactionType;
    private LocalDateTime createdAt;

}
