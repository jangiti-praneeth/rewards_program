package com.charter.rewards.dto;

/**
 * Reward points a customer earned in a single calendar month, e.g. "2024-01".
 */
public class MonthlyPoints {

    private String month; // format: yyyy-MM
    private int points;

    public MonthlyPoints() {
    }

    public MonthlyPoints(String month, int points) {
        this.month = month;
        this.points = points;
    }

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }
}
