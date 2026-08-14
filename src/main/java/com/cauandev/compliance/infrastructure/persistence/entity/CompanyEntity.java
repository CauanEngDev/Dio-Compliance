package com.cauandev.compliance.infrastructure.persistence.entity;

import com.cauandev.compliance.domain.Company;
import com.cauandev.compliance.domain.CompanyId;
import com.cauandev.compliance.domain.RiskAssesment;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.keyvalue.annotation.KeySpace;

import java.util.Optional;
import java.util.UUID;

@KeySpace("companies")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CompanyEntity {
    @Id
    private UUID id;
    private String name, registrationNumber;
    private RiskAssesment riskAssesment;

    public static CompanyEntity from(Company company) {
        return new CompanyEntity(
                company.getId().id(),
                company.getName(),
                company.getRegistrationNumber(),
                company.getRiskAssesment().orElse(null)
        );
    }

    public Company toDomain() {
        return new Company(
                new CompanyId(this.getId()),
                this.getName(),
                this.getRegistrationNumber(),
                Optional.ofNullable(this.getRiskAssesment())
        );
    }
}
