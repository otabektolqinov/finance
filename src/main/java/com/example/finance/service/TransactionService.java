package com.example.finance.service;

import com.example.finance.dto.HttpApiResponse;
import com.example.finance.dto.TransactionRequestDto;
import com.example.finance.dto.TransactionResponseDto;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public interface TransactionService {

    HttpApiResponse<TransactionResponseDto> createTransaction(TransactionRequestDto dto);

    HttpApiResponse<TransactionResponseDto> getTransactionById(Integer id);

    HttpApiResponse<List<TransactionResponseDto>> getAllTransactions();

    HttpApiResponse<List<TransactionResponseDto>> getAllTransactionsByUser(Integer id);

    HttpApiResponse<List<TransactionResponseDto>> getAllByPeriod(LocalDate from, LocalDate to);

    HttpApiResponse<List<TransactionResponseDto>> getAllByPeriodAndUser(Integer userId, LocalDate from, LocalDate to);
}
