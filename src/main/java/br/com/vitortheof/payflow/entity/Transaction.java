package br.com.vitortheof.payflow.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class Transaction {
    private final BigDecimal amount;
    private final LocalDateTime timestamp;


}
