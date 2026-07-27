package com.charter.rewards.service;

import com.charter.rewards.dto.CustomerRewardsSummary;
import com.charter.rewards.dto.MonthlyPoints;
import com.charter.rewards.model.Transaction;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.*;

@Service
public class RewardsCalculationService {

    private static final double TIER1_LOWER_BOUND = 50.0;
    private static final double TIER2_LOWER_BOUND = 100.0;
    private static final DateTimeFormatter MONTH_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM");

    /**
     * Reward points for a single transaction amount:
     *   - 2 points per dollar spent over $100
     *   - 1 point per dollar spent between $50 and $100
     *   - 0 points for the first $50
     *
     * Points are calculated on whole-dollar bands (fractional cents are
     * dropped per band) and the transaction amount is never negative.
     */
    public int calculatePointsForTransaction(double amount) {
        if (amount <= 0) {
            return 0;
        }

        int points = 0;

        if (amount > TIER2_LOWER_BOUND) {
            points += (int) Math.round((amount - TIER2_LOWER_BOUND) * 2);
            points += (int) Math.round(TIER2_LOWER_BOUND - TIER1_LOWER_BOUND); // full $50 mid-tier
        } else if (amount > TIER1_LOWER_BOUND) {
            points += (int) Math.round(amount - TIER1_LOWER_BOUND);
        }

        return points;
    }

    /**
     * Groups the given transactions by customer, then by month, summing
     * reward points for each, and provides an overall total per customer.
     */
    public List<CustomerRewardsSummary> calculateRewards(List<Transaction> transactions) {
        // customerId -> (month -> points)
        Map<String, Map<String, Integer>> pointsByCustomerAndMonth = new LinkedHashMap<>();
        Map<String, String> customerNames = new LinkedHashMap<>();

        for (Transaction tx : transactions) {
            String customerId = tx.getCustomerId();
            String month = tx.getTransactionDate().format(MONTH_FORMAT);
            int points = calculatePointsForTransaction(tx.getAmount());

            customerNames.putIfAbsent(customerId, tx.getCustomerName());

            pointsByCustomerAndMonth
                    .computeIfAbsent(customerId, k -> new TreeMap<>())
                    .merge(month, points, Integer::sum);
        }

        List<CustomerRewardsSummary> summaries = new ArrayList<>();
        for (Map.Entry<String, Map<String, Integer>> entry : pointsByCustomerAndMonth.entrySet()) {
            String customerId = entry.getKey();
            CustomerRewardsSummary summary = new CustomerRewardsSummary(customerId, customerNames.get(customerId));

            int total = 0;
            List<MonthlyPoints> monthlyList = new ArrayList<>();
            for (Map.Entry<String, Integer> monthEntry : entry.getValue().entrySet()) {
                monthlyList.add(new MonthlyPoints(monthEntry.getKey(), monthEntry.getValue()));
                total += monthEntry.getValue();
            }

            summary.setMonthlyPoints(monthlyList);
            summary.setTotalPoints(total);
            summaries.add(summary);
        }

        return summaries;
    }
}
