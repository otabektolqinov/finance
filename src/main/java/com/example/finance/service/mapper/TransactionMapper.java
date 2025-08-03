package com.example.finance.service.mapper;

import com.example.finance.dto.TransactionRequestDto;
import com.example.finance.dto.TransactionResponseDto;
import com.example.finance.enums.TransactionType;
import com.example.finance.model.Transaction;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", imports = {TransactionType.class})
public interface TransactionMapper {


    @Mapping(target = "users", ignore = true)
    @Mapping(target = "type", expression = "java(TransactionType.valueOf(dto.getTransactionType()))")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Transaction toEntity(TransactionRequestDto dto);

    @Mapping(target = "userId", expression = "java(transaction.getUsers().getId())")
    @Mapping(target = "transactionType", expression = "java(transaction.getType().toString())")
    TransactionResponseDto toDto(Transaction transaction);

}
