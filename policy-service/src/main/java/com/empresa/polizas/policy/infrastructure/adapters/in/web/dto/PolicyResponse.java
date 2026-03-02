package com.empresa.polizas.policy.infrastructure.adapters.in.web.dto;

import com.empresa.polizas.policy.domain.Policy;
import com.empresa.polizas.policy.domain.PolicyStatus;
import com.empresa.polizas.policy.domain.PolicyType;

import java.math.BigDecimal;
import java.time.LocalDate;

public record PolicyResponse(
        Long id,
        PolicyType tipo,
        PolicyStatus estado,
        LocalDate fechaInicio,
        LocalDate fechaFin,
        int mesesVigencia,
        BigDecimal canonMensual,
        BigDecimal prima
) {
    public static PolicyResponse fromDomain(Policy p) {
        return new PolicyResponse(
                p.getId(),
                p.getType(),
                p.getStatus(),
                p.getStartDate(),
                p.getEndDate(),
                p.getTermMonths(),
                p.getMonthlyRent(),
                p.getPremium()
        );
    }
}
