package com.empresa.polizas.risk.infrastructure.adapters.out.persistence;

import com.empresa.polizas.risk.application.port.out.RiskRepositoryPort;
import com.empresa.polizas.risk.domain.Risk;
import com.empresa.polizas.risk.domain.RiskStatus;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Component
public class RiskPersistenceAdapter implements RiskRepositoryPort {
    private final SpringDataRiskRepository repository;

    public RiskPersistenceAdapter(SpringDataRiskRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Risk> findByPolicyId(Long policyId) {
        return repository.findByPolicyId(policyId).stream().map(this::toDomain).toList();
    }

    @Override
    public Optional<Risk> findById(Long id) {
        return repository.findById(id).map(this::toDomain);
    }

    @Override
    public Risk save(Risk risk) {
        return toDomain(repository.save(toEntity(risk)));
    }

    @Override
    public long countActiveByPolicyId(Long policyId) {
        return repository.countByPolicyIdAndStatus(policyId, RiskStatus.ACTIVO);
    }

    @Override
    @Transactional
    public void cancelAllByPolicyId(Long policyId) {
        repository.cancelAllByPolicyId(policyId);
    }

    private Risk toDomain(RiskEntity entity) {
        Risk risk = new Risk();
        risk.setId(entity.getId());
        risk.setPolicyId(entity.getPolicyId());
        risk.setDescription(entity.getDescription());
        risk.setStatus(entity.getStatus());
        return risk;
    }

    private RiskEntity toEntity(Risk risk) {
        RiskEntity entity = new RiskEntity();
        entity.setId(risk.getId());
        entity.setPolicyId(risk.getPolicyId());
        entity.setDescription(risk.getDescription());
        entity.setStatus(risk.getStatus());
        return entity;
    }
}
