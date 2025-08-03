package com.example.finance.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransactionRequestDto {

    @NotNull(message = "userId cannot bu null")
    private Integer userId;
    @NotNull(message = "amount cannot be null")
    private Double amount;
    @NotBlank(message = "transactionType should be provided: ADD | SUBTRACT")
    private String transactionType;

}
