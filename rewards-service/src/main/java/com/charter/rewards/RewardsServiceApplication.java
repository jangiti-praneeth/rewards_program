package com.charter.rewards;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the Customer Rewards Points Service.
 *
 * Business rule:
 *  - 2 points for every dollar spent over $100 in a transaction
 *  - 1 point for every dollar spent between $50 and $100 in a transaction
 *  - $0 - $50 earns no points
 *
 *  Example: $120 purchase = 2x$20 (amount over 100) + 1x$50 (amount between 50-100) = 90 points
 */
@SpringBootApplication
public class RewardsServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(RewardsServiceApplication.class, args);
    }
}
