package com.charter.rewards.dto;

import java.util.ArrayList;
import java.util.List;

/**
 * Full rewards summary for one customer over the requested period:
 * a breakdown per month plus the running total.
 */
public class CustomerRewardsSummary {

    private String customerId;
    private String customerName;
    private List<MonthlyPoints> monthlyPoints = new ArrayList<>();
    private int totalPoints;

    public CustomerRewardsSummary() {
    }

    public CustomerRewardsSummary(String customerId, String customerName) {
        this.customerId = customerId;
        this.customerName = customerName;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public List<MonthlyPoints> getMonthlyPoints() {
        return monthlyPoints;
    }

    public void setMonthlyPoints(List<MonthlyPoints> monthlyPoints) {
        this.monthlyPoints = monthlyPoints;
    }

    public int getTotalPoints() {
        return totalPoints;
    }

    public void setTotalPoints(int totalPoints) {
        this.totalPoints = totalPoints;
    }
}
