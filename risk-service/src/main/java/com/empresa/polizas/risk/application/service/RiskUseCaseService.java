package com.empresa.polizas.risk.application.service;

import com.empresa.polizas.risk.application.port.out.PolicyLookupPort;
import com.empresa.polizas.risk.application.port.out.RiskRepositoryPort;
import com.empresa.polizas.risk.domain.Risk;
import com.empresa.polizas.risk.domain.RiskStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RiskUseCaseService {
    private final RiskRepositoryPort riskRepositoryPort;
    private final PolicyLookupPort policyLookupPort;

    public RiskUseCaseService(RiskRepositoryPort riskRepositoryPort, PolicyLookupPort policyLookupPort) {
        this.riskRepositoryPort = riskRepositoryPort;
        this.policyLookupPort = policyLookupPort;
    }

    @Transactional(readOnly = true)
    public List<Risk> listByPolicy(Long policyId) {
        return riskRepositoryPort.findByPolicyId(policyId);
    }

    @Transactional
    public Risk addRisk(Long policyId, String description) {
        PolicyLookupPort.PolicySnapshot policy = policyLookupPort.getPolicy(policyId);
        if ("CANCELADA".equals(policy.estado())) {
            throw new IllegalStateException("No se puede agregar riesgo a una poliza cancelada");
        }
        if ("INDIVIDUAL".equals(policy.tipo()) && riskRepositoryPort.countActiveByPolicyId(policyId) >= 1) {
            throw new IllegalStateException("Una poliza individual solo puede tener un riesgo activo");
        }
        Risk risk = new Risk();
        risk.setPolicyId(policyId);
        risk.setDescription(description);
        risk.setStatus(RiskStatus.ACTIVO);
        return riskRepositoryPort.save(risk);
    }

    @Transactional
    public Risk cancelRisk(Long riskId) {
        Risk risk = riskRepositoryPort.findById(riskId)
                .orElseThrow(() -> new IllegalArgumentException("Riesgo no encontrado"));
        risk.cancel();
        return riskRepositoryPort.save(risk);
    }

    @Transactional
    public void cancelAllByPolicy(Long policyId) {
        riskRepositoryPort.cancelAllByPolicyId(policyId);
    }
}
