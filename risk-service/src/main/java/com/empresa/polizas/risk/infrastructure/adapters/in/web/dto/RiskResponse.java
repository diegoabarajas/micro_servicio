package com.empresa.polizas.risk.infrastructure.adapters.in.web.dto;

import com.empresa.polizas.risk.domain.Risk;
import com.empresa.polizas.risk.domain.RiskStatus;

public record RiskResponse(Long id, Long polizaId, String descripcion, RiskStatus estado) {
    public static RiskResponse fromDomain(Risk risk) {
        return new RiskResponse(risk.getId(), risk.getPolicyId(), risk.getDescription(), risk.getStatus());
    }
}
