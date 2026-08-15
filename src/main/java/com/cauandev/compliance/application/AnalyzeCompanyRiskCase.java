package com.cauandev.compliance.application;

import com.cauandev.compliance.domain.Company;
import com.cauandev.compliance.domain.CompanyRepository;
import com.cauandev.compliance.domain.CompliancePolicy;
import com.cauandev.compliance.domain.ComplianceScreening;
import com.cauandev.compliance.infrastructure.rest.client.AntiMoneyLaunderingClient;
import com.cauandev.compliance.infrastructure.rest.client.SanctionClient;
import org.springframework.stereotype.Service;

@Service
public class AnalyzeCompanyRiskCase {
    private final SanctionClient sanctionClient;
    private final AntiMoneyLaunderingClient antiMoneyLaunderingClient;
    private final CompanyRepository companyRepository;

    public AnalyzeCompanyRiskCase(SanctionClient sanctionClient, AntiMoneyLaunderingClient antiMoneyLaunderingClient, CompanyRepository companyRepository) {
        this.sanctionClient = sanctionClient;
        this.antiMoneyLaunderingClient = antiMoneyLaunderingClient;
        this.companyRepository = companyRepository;
    }

    public void execute(Company company) {
        /* A partir daqui o professor do curso usou uma API Mockada que eu não tenho acesso,
           mas como irei apenas replicar o código para fins de estudos e revisão, não me importarei
           com testes (até porque ele testa nas aulas).
         */
        var sanctions = sanctionClient.getCompanyRisk(company.getRegistrationNumber()).toDomain();
        var amlProfile = antiMoneyLaunderingClient.screening(company.getRegistrationNumber()).toDomain();

        var screening = new ComplianceScreening(sanctions, amlProfile);
        var riskAssessment = CompliancePolicy.evaluate(screening);

        company.applyRiskAssesment(riskAssessment);
        companyRepository.save(company);
    }
}
