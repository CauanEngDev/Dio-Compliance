package com.cauandev.compliance.infrastructure.persistence.event;

import com.cauandev.compliance.application.AnalyzeCompanyRiskCase;
import com.cauandev.compliance.infrastructure.persistence.entity.CompanyEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.rest.core.annotation.HandleAfterCreate;
import org.springframework.data.rest.core.annotation.RepositoryEventHandler;
import org.springframework.stereotype.Component;

@Component
@RepositoryEventHandler
public class CompanyEventHandler {
    private static Logger logger = LoggerFactory.getLogger(CompanyEventHandler.class);

    private AnalyzeCompanyRiskCase analyzeCompanyRiskCase;

    public CompanyEventHandler(AnalyzeCompanyRiskCase analyzeCompanyRiskCase) {
        this.analyzeCompanyRiskCase = analyzeCompanyRiskCase;
    }

    @HandleAfterCreate
    public void handleBeforeCreate(CompanyEntity entity) {
        logger.info("handleBeforeCreate {}", entity);
        analyzeCompanyRiskCase.execute(entity.toDomain());
    }
}
