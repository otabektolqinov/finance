package com.example.finance.model;

import com.example.finance.enums.TransactionType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private Users users;
    private Double amount;
    @Enumerated(value = EnumType.STRING)
    private TransactionType type;
    @CreationTimestamp
    private LocalDateTime createdAt;

}
