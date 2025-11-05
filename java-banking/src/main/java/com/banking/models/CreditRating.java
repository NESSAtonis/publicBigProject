package com.banking.models;

public enum CreditRating {
    EXCELLENT("Excellent", 800, 850),
    VERY_GOOD("Very Good", 740, 799),
    GOOD("Good", 670, 739),
    FAIR("Fair", 580, 669),
    POOR("Poor", 300, 579);

    private final String displayName;
    private final int minScore;
    private final int maxScore;

    CreditRating(String displayName, int minScore, int maxScore) {
        this.displayName = displayName;
        this.minScore = minScore;
        this.maxScore = maxScore;
    }

    public String getDisplayName() { return displayName; }
    public int getMinScore() { return minScore; }
    public int getMaxScore() { return maxScore; }
}
