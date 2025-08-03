package com.example.finance.service.impl;

import com.example.finance.dto.HttpApiResponse;
import com.example.finance.dto.TransactionRequestDto;
import com.example.finance.dto.TransactionResponseDto;
import com.example.finance.enums.TransactionType;
import com.example.finance.exceptions.InsufficientBalanceException;
import com.example.finance.model.Transaction;
import com.example.finance.model.Users;
import com.example.finance.repository.TransactionRepository;
import com.example.finance.repository.UserRepository;
import com.example.finance.service.TransactionService;
import com.example.finance.service.mapper.TransactionMapper;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;
    private final TransactionMapper transactionMapper;

    @Override
    public HttpApiResponse<TransactionResponseDto> createTransaction(TransactionRequestDto dto) {
        Users users = userRepository.findById(dto.getUserId()).orElseThrow(
                ()-> new EntityNotFoundException(String.format("User with %d id is not found", dto.getUserId()))
        );

        Double balance = users.getBalance();
        if (dto.getTransactionType().equals("ADD"))
            users.setBalance(balance + dto.getAmount());
        else if (dto.getTransactionType().equals("SUBTRACT") && balance != 0 && balance > dto.getAmount())
            users.setBalance(balance - dto.getAmount());
        else
            throw new InsufficientBalanceException("Insufficient balance to withdraw");

        Transaction entity = transactionMapper.toEntity(dto);
        entity.setUsers(users);

        Transaction transaction = transactionRepository.save(entity);
        return HttpApiResponse.<TransactionResponseDto>builder()
                .message("Transaction successfully made")
                .status(HttpStatus.CREATED)
                .responseCode(HttpStatus.CREATED.value())
                .success(true)
                .content(transactionMapper.toDto(transaction))
                .build();
    }

    @Override
    public HttpApiResponse<TransactionResponseDto> getTransactionById(Integer id) {
        Transaction transaction = transactionRepository.findById(id).orElseThrow(
                () -> new EntityNotFoundException(String.format("Transaction with %d id is not found", id)
                )
        );
        System.out.println(transaction);

        return HttpApiResponse.<TransactionResponseDto>builder()
                .content(transactionMapper.toDto(transaction))
                .success(true)
                .responseCode(HttpStatus.OK.value())
                .message("OK")
                .status(HttpStatus.OK)
                .build();
    }

    @Override
    public HttpApiResponse<List<TransactionResponseDto>> getAllTransactions() {
        List<Transaction> all = transactionRepository.findAll();
        if (all.isEmpty())
            throw new EntityNotFoundException("There is no transaction yet");

        return HttpApiResponse.<List<TransactionResponseDto>>builder()
                .status(HttpStatus.OK)
                .responseCode(HttpStatus.OK.value())
                .success(true)
                .content(all.stream().map(transactionMapper::toDto).collect(Collectors.toList()))
                .message("OK")
                .build();
    }

    @Override
    public HttpApiResponse<List<TransactionResponseDto>> getAllTransactionsByUser(Integer id) {
        if (!userRepository.existsById(id))
            throw new EntityNotFoundException(String.format("User with %d id does not exist", id));

        List<Transaction> allByUser = transactionRepository.findAllByUsers_Id(id);
        if (allByUser.isEmpty())
            throw new EntityNotFoundException("There is no transaction done by this user yet");

        return HttpApiResponse.<List<TransactionResponseDto>>builder()
                .status(HttpStatus.OK)
                .responseCode(HttpStatus.OK.value())
                .success(true)
                .content(allByUser.stream().map(transactionMapper::toDto).collect(Collectors.toList()))
                .message("OK")
                .build();
    }

    @Override
    public HttpApiResponse<List<TransactionResponseDto>> getAllByPeriod(LocalDate from, LocalDate to) {
        LocalDateTime fromDateTime = from.atStartOfDay();
        LocalDateTime toDateTime = to.plusDays(1).atStartOfDay();
        List<Transaction> allByPeriod = transactionRepository.findAllByCreatedAtBetween(fromDateTime, toDateTime);

        if (allByPeriod.isEmpty())
            throw new EntityNotFoundException("There is no transaction done in this period");

        return HttpApiResponse.<List<TransactionResponseDto>>builder()
                .status(HttpStatus.OK)
                .responseCode(HttpStatus.OK.value())
                .success(true)
                .content(allByPeriod.stream().map(transactionMapper::toDto).collect(Collectors.toList()))
                .message("OK")
                .build();
    }

    @Override
    public HttpApiResponse<List<TransactionResponseDto>> getAllByPeriodAndUser(
            Integer userId, LocalDate from, LocalDate to
    ) {
        LocalDateTime fromDateTime = from.atStartOfDay();
        LocalDateTime toDateTime = to.plusDays(1).atStartOfDay();
        List<Transaction> allByUserAndPeriod = transactionRepository.findAllByCreatedAtBetweenAndUsersId(fromDateTime, toDateTime, userId);
        if (allByUserAndPeriod.isEmpty())
            throw new EntityNotFoundException("There is no transaction done by this user in this period");

        return HttpApiResponse.<List<TransactionResponseDto>>builder()
                .status(HttpStatus.OK)
                .responseCode(HttpStatus.OK.value())
                .success(true)
                .content(allByUserAndPeriod.stream().map(transactionMapper::toDto).collect(Collectors.toList()))
                .message("OK")
                .build();
    }
}
