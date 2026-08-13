package com.cauandev.compliance.domain;

public record RiskAssesment(int score, RiskLevel level, RiskAssesmentStatus status) {
    public RiskAssesment(int score, RiskAssesmentStatus status) {
        this(score, determineRiskLevel(score, status), status);
    }

    private static RiskLevel determineRiskLevel(int score, RiskAssesmentStatus status) {
        if (status == RiskAssesmentStatus.REJECTED) return RiskLevel.CRITICAL;
        if (score > 70) return RiskLevel.HIGH;
        if (score > 30) return RiskLevel.MEDIUM;
        return RiskLevel.LOW;
    }
}
