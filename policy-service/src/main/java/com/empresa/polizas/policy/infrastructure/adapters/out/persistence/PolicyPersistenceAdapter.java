package com.empresa.polizas.policy.infrastructure.adapters.out.persistence;

import com.empresa.polizas.policy.application.port.out.PolicyRepositoryPort;
import com.empresa.polizas.policy.domain.Policy;
import com.empresa.polizas.policy.domain.PolicyStatus;
import com.empresa.polizas.policy.domain.PolicyType;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class PolicyPersistenceAdapter implements PolicyRepositoryPort {
    private final SpringDataPolicyRepository repository;

    public PolicyPersistenceAdapter(SpringDataPolicyRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Policy> findAllByFilters(PolicyType type, PolicyStatus status) {
        List<PolicyEntity> entities;
        if (type != null && status != null) {
            entities = repository.findByTypeAndStatus(type, status);
        } else if (type != null) {
            entities = repository.findByType(type);
        } else if (status != null) {
            entities = repository.findByStatus(status);
        } else {
            entities = repository.findAll();
        }
        return entities.stream().map(this::toDomain).toList();
    }

    @Override
    public Optional<Policy> findById(Long id) {
        return repository.findById(id).map(this::toDomain);
    }

    @Override
    public Policy save(Policy policy) {
        PolicyEntity entity = toEntity(policy);
        return toDomain(repository.save(entity));
    }

    private Policy toDomain(PolicyEntity entity) {
        Policy policy = new Policy();
        policy.setId(entity.getId());
        policy.setType(entity.getType());
        policy.setStatus(entity.getStatus());
        policy.setStartDate(entity.getStartDate());
        policy.setEndDate(entity.getEndDate());
        policy.setTermMonths(entity.getTermMonths());
        policy.setMonthlyRent(entity.getMonthlyRent());
        policy.setPremium(entity.getPremium());
        return policy;
    }

    private PolicyEntity toEntity(Policy policy) {
        PolicyEntity entity = new PolicyEntity();
        entity.setId(policy.getId());
        entity.setType(policy.getType());
        entity.setStatus(policy.getStatus());
        entity.setStartDate(policy.getStartDate());
        entity.setEndDate(policy.getEndDate());
        entity.setTermMonths(policy.getTermMonths());
        entity.setMonthlyRent(policy.getMonthlyRent());
        entity.setPremium(policy.getPremium());
        return entity;
    }
}
