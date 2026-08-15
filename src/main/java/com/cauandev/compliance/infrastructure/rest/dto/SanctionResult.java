package com.cauandev.compliance.infrastructure.rest.dto;

import com.cauandev.compliance.domain.ComplianceScreening;
import com.cauandev.compliance.infrastructure.rest.client.SanctionClient;

import java.util.List;

public record SanctionResult(List<SanctionMatch> matches) {
    public record SanctionMatch(
            String entity,
            String list,
            String reason,
            Double confidenceScore
    ) {}

    public List<ComplianceScreening.SanctionIdentity> toDomain() {
        if (matches == null) {
            return List.of();
        }

        return matches.stream()
                .map(match -> new ComplianceScreening.SanctionIdentity(
                        match.entity,
                        match.list,
                        match.reason,
                        match.confidenceScore() != null ? match.confidenceScore : 0.0
                )).toList();
    }
}
