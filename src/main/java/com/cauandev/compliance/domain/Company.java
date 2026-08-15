package com.cauandev.compliance.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Optional;

@AllArgsConstructor
@NoArgsConstructor
@Getter
public class Company {
    private CompanyId id;
    private String name;
    private String registrationNumber;
    private Optional<RiskAssesment> riskAssesment;

    public void applyRiskAssesment(RiskAssesment riskAssesment) {
        this.riskAssesment = Optional.of(riskAssesment);
    }
}
