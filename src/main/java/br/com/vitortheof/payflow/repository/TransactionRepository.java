package br.com.vitortheof.payflow.repository;

import br.com.vitortheof.payflow.entity.Transaction;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

@Repository
public class TransactionRepository {
    private final Queue<Transaction> transactions = new ConcurrentLinkedQueue<>();

    public void add(Transaction transaction) {
        transactions.add(transaction);
    }

    public List<Transaction> findAll() {
        return new ArrayList<>(transactions);
    }

    public void removerExpiradas(LocalDateTime limite) {
        while (!transactions.isEmpty() && transactions.peek().getTimestamp().isBefore(limite)) {
            transactions.poll();
        }
    }

    public void clear() {
        transactions.clear();
    }
}
