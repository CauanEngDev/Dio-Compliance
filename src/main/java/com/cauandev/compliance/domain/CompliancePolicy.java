package com.cauandev.compliance.domain;

public class CompliancePolicy {

    public static RiskAssesment evaluate(ComplianceScreening screening) {
        var status = RiskAssesmentStatus.APPROVED;

        boolean hasCriticalSanction = screening.sanctions().stream()
                .anyMatch(s -> s.confidence() > 0.8);

        if (hasCriticalSanction) {
            status = RiskAssesmentStatus.REJECTED;
        } else if (screening.amlProfile().isPepPresent()) {
            status = RiskAssesmentStatus.MANUAL_REVIEW;
        }

        int amlScore = screening.amlProfile().riskScore();

        if (status == RiskAssesmentStatus.APPROVED && amlScore > 70) {
            status = RiskAssesmentStatus.MANUAL_REVIEW;
        }

        return new RiskAssesment(amlScore, status);
    }
}
