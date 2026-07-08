package br.com.vitortheof.payflow.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
public class TransactionRequestDto {
    @NotNull(message = "O valor é obrigatório")
    @PositiveOrZero(message = "O valor não pode ser negativo")
    private BigDecimal amount;
    @NotNull(message = "O timestamp é obrigatório")
    @PastOrPresent(message = "O timestamp não pode ser no futuro")
    private LocalDateTime timestamp;
}
