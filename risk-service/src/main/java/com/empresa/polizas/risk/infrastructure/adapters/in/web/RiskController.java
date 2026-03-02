package com.empresa.polizas.risk.infrastructure.adapters.in.web;

import com.empresa.polizas.risk.application.service.RiskUseCaseService;
import com.empresa.polizas.risk.domain.Risk;
import com.empresa.polizas.risk.infrastructure.adapters.in.web.dto.CreateRiskRequest;
import com.empresa.polizas.risk.infrastructure.adapters.in.web.dto.RiskResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping
public class RiskController {
    private final RiskUseCaseService riskUseCaseService;

    public RiskController(RiskUseCaseService riskUseCaseService) {
        this.riskUseCaseService = riskUseCaseService;
    }

    @GetMapping("/polizas/{id}/riesgos")
    public List<RiskResponse> listByPolicy(@PathVariable("id") Long policyId) {
        return riskUseCaseService.listByPolicy(policyId).stream().map(RiskResponse::fromDomain).toList();
    }

    @PostMapping("/polizas/{id}/riesgos")
    public RiskResponse addRisk(@PathVariable("id") Long policyId, @Valid @RequestBody CreateRiskRequest request) {
        Risk created = riskUseCaseService.addRisk(policyId, request.descripcion());
        return RiskResponse.fromDomain(created);
    }

    @PostMapping("/riesgos/{id}/cancelar")
    public RiskResponse cancelRisk(@PathVariable("id") Long riskId) {
        return RiskResponse.fromDomain(riskUseCaseService.cancelRisk(riskId));
    }
}
