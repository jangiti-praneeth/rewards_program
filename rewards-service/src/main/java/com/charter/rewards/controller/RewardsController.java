package com.charter.rewards.controller;

import com.charter.rewards.dto.CustomerRewardsSummary;
import com.charter.rewards.model.Transaction;
import com.charter.rewards.service.RewardsCalculationService;
import com.charter.rewards.service.SampleDataService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rewards")
public class RewardsController {

    private final RewardsCalculationService rewardsCalculationService;
    private final SampleDataService sampleDataService;

    public RewardsController(RewardsCalculationService rewardsCalculationService,
                              SampleDataService sampleDataService) {
        this.rewardsCalculationService = rewardsCalculationService;
        this.sampleDataService = sampleDataService;
    }

    /**
     * POST /api/rewards/calculate
     * Body: a JSON array of transactions.
     * Returns: per-customer, per-month reward points plus a running total.
     */
    @PostMapping("/calculate")
    public ResponseEntity<List<CustomerRewardsSummary>> calculateRewards(
            @Valid @RequestBody List<Transaction> transactions) {
        return ResponseEntity.ok(rewardsCalculationService.calculateRewards(transactions));
    }

    /**
     * GET /api/rewards/demo
     * Runs the calculation against a built-in sample dataset so the
     * behavior can be seen without needing to construct a request body.
     */
    @GetMapping("/demo")
    public ResponseEntity<List<CustomerRewardsSummary>> demo() {
        List<Transaction> sample = sampleDataService.getSampleTransactions();
        return ResponseEntity.ok(rewardsCalculationService.calculateRewards(sample));
    }

    /**
     * GET /api/rewards/demo/transactions
     * Exposes the raw sample transactions used by /demo, for reference.
     */
    @GetMapping("/demo/transactions")
    public ResponseEntity<List<Transaction>> demoTransactions() {
        return ResponseEntity.ok(sampleDataService.getSampleTransactions());
    }
}
