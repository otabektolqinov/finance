package com.example.finance.controller;

import com.example.finance.dto.HttpApiResponse;
import com.example.finance.dto.TransactionRequestDto;
import com.example.finance.dto.TransactionResponseDto;
import com.example.finance.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/transaction")
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping
    public ResponseEntity<HttpApiResponse<TransactionResponseDto>> createTransaction(
            @RequestBody @Valid TransactionRequestDto dto
    ){
        HttpApiResponse<TransactionResponseDto> response = transactionService.createTransaction(dto);
        return ResponseEntity.status(response.getStatus()).body(response);
    }

    @GetMapping
    public ResponseEntity<HttpApiResponse<TransactionResponseDto>> getTransactionById(@RequestParam("id") Integer id){
        HttpApiResponse<TransactionResponseDto> response = transactionService.getTransactionById(id);
        return ResponseEntity.status(response.getStatus()).body(response);
    }

    @GetMapping("/get-all")
    public ResponseEntity<HttpApiResponse<List<TransactionResponseDto>>> getAllTransactions(){
        HttpApiResponse<List<TransactionResponseDto>> response = transactionService.getAllTransactions();
        return ResponseEntity.status(response.getStatus()).body(response);
    }

    @GetMapping("/get-all-by-user")
    public ResponseEntity<HttpApiResponse<List<TransactionResponseDto>>> getAllTransactionsByUser(
            @RequestParam("userId") Integer id
    ){
        HttpApiResponse<List<TransactionResponseDto>> response = transactionService.getAllTransactionsByUser(id);
        return ResponseEntity.status(response.getStatus()).body(response);
    }

    @GetMapping("/get-all-by-period")
    public ResponseEntity<HttpApiResponse<List<TransactionResponseDto>>> getAllByPeriod(
            @RequestParam("fromDate") LocalDate from,
            @RequestParam("toDate") LocalDate to
    ){
        HttpApiResponse<List<TransactionResponseDto>> response = transactionService.getAllByPeriod(from, to);
        return ResponseEntity.status(response.getStatus()).body(response);
    }

    @GetMapping("/get-all-by-period-and-user")
    public ResponseEntity<HttpApiResponse<List<TransactionResponseDto>>> getAllByPeriodAndUser(
            @RequestParam("userId") Integer userId,
            @RequestParam("fromDate") LocalDate from,
            @RequestParam("toDate") LocalDate to
    ){
        HttpApiResponse<List<TransactionResponseDto>> response = transactionService.getAllByPeriodAndUser(userId, from, to);
        return ResponseEntity.status(response.getStatus()).body(response);
    }
}
