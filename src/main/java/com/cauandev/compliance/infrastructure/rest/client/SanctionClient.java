package com.cauandev.compliance.infrastructure.rest.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// Em URL deveria colocar o endereço do mock
@FeignClient(name = "sanction-client", url = " ")
public interface SanctionClient {
    @GetMapping("sactions/companies/{registrationNumber}")
    void getCompanyRisk(@PathVariable String registrationNumber);
}
