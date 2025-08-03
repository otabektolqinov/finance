package com.example.finance.repository;

import com.example.finance.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Integer> {
    List<Transaction> findAllByUsers_Id(Integer usersId);

    List<Transaction> findAllByCreatedAtBetween(LocalDateTime from, LocalDateTime to);

    List<Transaction> findAllByCreatedAtBetweenAndUsersId(LocalDateTime from, LocalDateTime to, Integer userId);

}
