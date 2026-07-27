package com.charter.rewards.service;

import com.charter.rewards.dto.CustomerRewardsSummary;
import com.charter.rewards.dto.MonthlyPoints;
import com.charter.rewards.model.Transaction;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RewardsCalculationServiceTest {

    private final RewardsCalculationService service = new RewardsCalculationService();

    @Test
    void exampleFromSpec_120DollarPurchase_earns90Points() {
        assertEquals(90, service.calculatePointsForTransaction(120.0));
    }

    @Test
    void purchaseUnder50_earnsZeroPoints() {
        assertEquals(0, service.calculatePointsForTransaction(30.0));
        assertEquals(0, service.calculatePointsForTransaction(50.0));
    }

    @Test
    void purchaseBetween50And100_earnsOnePointPerDollarOverFifty() {
        assertEquals(25, service.calculatePointsForTransaction(75.0));
        assertEquals(50, service.calculatePointsForTransaction(100.0));
    }

    @Test
    void purchaseOver100_earnsFiftyPlusDoublePointsOverHundred() {
        assertEquals(150, service.calculatePointsForTransaction(150.0));
        assertEquals(250, service.calculatePointsForTransaction(200.0));
    }

    @Test
    void zeroOrNegativeAmount_earnsZeroPoints() {
        assertEquals(0, service.calculatePointsForTransaction(0.0));
        assertEquals(0, service.calculatePointsForTransaction(-20.0));
    }

    @Test
    void aggregatesPointsPerCustomerPerMonthAndTotal() {
        List<Transaction> transactions = List.of(
                new Transaction("C1", "Alice", 120.0, LocalDate.of(2024, 1, 15)),
                new Transaction("C1", "Alice", 75.0, LocalDate.of(2024, 1, 20)),
                new Transaction("C1", "Alice", 200.0, LocalDate.of(2024, 2, 5)),
                new Transaction("C2", "Bob", 50.0, LocalDate.of(2024, 1, 10))
        );

        List<CustomerRewardsSummary> summaries = service.calculateRewards(transactions);

        assertEquals(2, summaries.size());

        CustomerRewardsSummary alice = summaries.stream()
                .filter(s -> s.getCustomerId().equals("C1"))
                .findFirst().orElseThrow();

        assertEquals(2, alice.getMonthlyPoints().size());
        MonthlyPoints jan = alice.getMonthlyPoints().stream()
                .filter(m -> m.getMonth().equals("2024-01")).findFirst().orElseThrow();
        MonthlyPoints feb = alice.getMonthlyPoints().stream()
                .filter(m -> m.getMonth().equals("2024-02")).findFirst().orElseThrow();

        assertEquals(90 + 25, jan.getPoints());
        assertEquals(250, feb.getPoints());
        assertEquals(90 + 25 + 250, alice.getTotalPoints());

        CustomerRewardsSummary bob = summaries.stream()
                .filter(s -> s.getCustomerId().equals("C2"))
                .findFirst().orElseThrow();
        assertEquals(0, bob.getTotalPoints());
    }
}
