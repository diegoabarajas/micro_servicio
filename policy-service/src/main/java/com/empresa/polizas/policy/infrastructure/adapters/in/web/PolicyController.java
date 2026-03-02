package com.empresa.polizas.policy.infrastructure.adapters.in.web;

import com.empresa.polizas.policy.application.service.PolicyUseCaseService;
import com.empresa.polizas.policy.domain.Policy;
import com.empresa.polizas.policy.domain.PolicyStatus;
import com.empresa.polizas.policy.domain.PolicyType;
import com.empresa.polizas.policy.infrastructure.adapters.in.web.dto.PolicyResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/polizas")
public class PolicyController {
    private final PolicyUseCaseService policyUseCaseService;

    public PolicyController(PolicyUseCaseService policyUseCaseService) {
        this.policyUseCaseService = policyUseCaseService;
    }

    @GetMapping
    public List<PolicyResponse> listPolicies(
            @RequestParam(required = false) PolicyType tipo,
            @RequestParam(required = false) PolicyStatus estado
    ) {
        return policyUseCaseService.listPolicies(tipo, estado).stream().map(PolicyResponse::fromDomain).toList();
    }

    @PostMapping("/{id}/renovar")
    public PolicyResponse renewPolicy(@PathVariable Long id) {
        Policy renewed = policyUseCaseService.renew(id);
        return PolicyResponse.fromDomain(renewed);
    }

    @PostMapping("/{id}/cancelar")
    public PolicyResponse cancelPolicy(@PathVariable Long id) {
        Policy canceled = policyUseCaseService.cancel(id);
        return PolicyResponse.fromDomain(canceled);
    }

    @GetMapping("/internal/{id}")
    public PolicyResponse getPolicyInternal(@PathVariable Long id) {
        return PolicyResponse.fromDomain(policyUseCaseService.getById(id));
    }
}
