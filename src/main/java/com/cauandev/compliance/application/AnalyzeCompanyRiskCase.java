package com.cauandev.compliance.application;

import com.cauandev.compliance.domain.Company;
import com.cauandev.compliance.infrastructure.rest.client.SanctionClient;
import org.springframework.stereotype.Service;

@Service
public class AnalyzeCompanyRiskCase {
    private final SanctionClient sanctionClient;

    public AnalyzeCompanyRiskCase(SanctionClient sanctionClient) {
        this.sanctionClient = sanctionClient;
    }

    public void execute(Company domain) {
        /* A partir daqui o professor do curso usou uma API Mockada que eu não tenho acesso,
           mas como irei apenas replicar o código para fins de estudos e revisão, não me importarei
           com testes (até porque ele testa nas aulas).
         */
        var sanctions = sanctionClient.getCompanyRisk(domain.getRegistrationNumber());
    }
}
