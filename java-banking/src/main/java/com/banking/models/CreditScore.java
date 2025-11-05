package com.banking.models;

import java.time.LocalDateTime;

public class CreditScore {
    private int score;
    private CreditRating rating;
    private LocalDateTime lastUpdated;
    private String reportingAgency;

    public CreditScore(int score) {
        this.score = score;
        this.rating = calculateRating(score);
        this.lastUpdated = LocalDateTime.now();
        this.reportingAgency = "National Credit Bureau";
    }

    private CreditRating calculateRating(int score) {
        if (score >= 800) return CreditRating.EXCELLENT;
        if (score >= 740) return CreditRating.VERY_GOOD;
        if (score >= 670) return CreditRating.GOOD;
        if (score >= 580) return CreditRating.FAIR;
        return CreditRating.POOR;
    }

    public void updateScore(int newScore) {
        this.score = newScore;
        this.rating = calculateRating(newScore);
        this.lastUpdated = LocalDateTime.now();
    }

    public boolean isEligibleForLoan(int minimumScore) {
        return this.score >= minimumScore;
    }

    // Getters
    public int getScore() { return score; }
    public CreditRating getRating() { return rating; }
    public LocalDateTime getLastUpdated() { return lastUpdated; }
    public String getReportingAgency() { return reportingAgency; }

    @Override
    public String toString() {
        return String.format("Credit Score: %d (%s)", score, rating);
    }
}
