package br.com.vitortheof.payflow.service;

import br.com.vitortheof.payflow.dto.TransactionRequestDto;
import br.com.vitortheof.payflow.dto.TransactionStatsResponseDto;
import br.com.vitortheof.payflow.entity.Transaction;
import br.com.vitortheof.payflow.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.DoubleSummaryStatistics;
import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Value("${payflow.transactions.window-seconds}")
    private long windowSeconds;


    public void create(TransactionRequestDto dto) {
        Transaction transaction = new Transaction(dto.getAmount(), dto.getTimestamp());
        transactionRepository.add(transaction);
    }

    public TransactionStatsResponseDto getStats() {
        LocalDateTime limite = LocalDateTime.now().minusSeconds(windowSeconds);

        transactionRepository.removerExpiradas(limite);

        List<Transaction> transactions = transactionRepository.findAll();

        if (transactions.isEmpty()) {
            return new TransactionStatsResponseDto(
                    0,
                    BigDecimal.ZERO,
                    BigDecimal.ZERO,
                    BigDecimal.ZERO,
                    BigDecimal.ZERO);
        }

        DoubleSummaryStatistics stats = transactions.stream()
                .mapToDouble(t -> t.getAmount().doubleValue())
                .summaryStatistics();

        TransactionStatsResponseDto dto =
                new TransactionStatsResponseDto(stats.getCount(),
                        BigDecimal.valueOf(stats.getSum()),
                        BigDecimal.valueOf(stats.getAverage()),
                        BigDecimal.valueOf(stats.getMin()),
                        BigDecimal.valueOf(stats.getMax()));

        return dto;
    }

    public void deleteAll() {
        transactionRepository.clear();
    }

}
