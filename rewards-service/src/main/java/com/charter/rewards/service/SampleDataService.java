package com.charter.rewards.service;

import com.charter.rewards.model.Transaction;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

/**
 * Provides a made-up dataset of transactions spanning three months for a
 * few customers, purely to demonstrate the rewards calculation end to end.
 */
@Service
public class SampleDataService {

    public List<Transaction> getSampleTransactions() {
        return List.of(
                // Customer 1: Alice - spans Jan, Feb, Mar
                new Transaction("C001", "Alice Johnson", 120.00, LocalDate.of(2024, 1, 15)),
                new Transaction("C001", "Alice Johnson", 75.50, LocalDate.of(2024, 1, 22)),
                new Transaction("C001", "Alice Johnson", 45.00, LocalDate.of(2024, 2, 3)),
                new Transaction("C001", "Alice Johnson", 200.00, LocalDate.of(2024, 2, 18)),
                new Transaction("C001", "Alice Johnson", 90.00, LocalDate.of(2024, 3, 5)),

                // Customer 2: Bob - spans Jan, Mar
                new Transaction("C002", "Bob Martinez", 55.00, LocalDate.of(2024, 1, 10)),
                new Transaction("C002", "Bob Martinez", 130.75, LocalDate.of(2024, 1, 28)),
                new Transaction("C002", "Bob Martinez", 25.00, LocalDate.of(2024, 3, 12)),

                // Customer 3: Carla - Feb only, multiple transactions same month
                new Transaction("C003", "Carla Diaz", 100.00, LocalDate.of(2024, 2, 1)),
                new Transaction("C003", "Carla Diaz", 250.00, LocalDate.of(2024, 2, 20)),
                new Transaction("C003", "Carla Diaz", 60.25, LocalDate.of(2024, 2, 27))
        );
    }
}
