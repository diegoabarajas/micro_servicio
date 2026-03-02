package com.empresa.polizas.risk.application.port.out;

import com.empresa.polizas.risk.domain.Risk;

import java.util.List;
import java.util.Optional;

public interface RiskRepositoryPort {
    List<Risk> findByPolicyId(Long policyId);
    Optional<Risk> findById(Long id);
    Risk save(Risk risk);
    long countActiveByPolicyId(Long policyId);
    void cancelAllByPolicyId(Long policyId);
}
