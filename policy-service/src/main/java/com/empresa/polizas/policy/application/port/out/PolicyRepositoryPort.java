package com.empresa.polizas.policy.application.port.out;

import com.empresa.polizas.policy.domain.Policy;
import com.empresa.polizas.policy.domain.PolicyStatus;
import com.empresa.polizas.policy.domain.PolicyType;

import java.util.List;
import java.util.Optional;

public interface PolicyRepositoryPort {
    List<Policy> findAllByFilters(PolicyType type, PolicyStatus status);
    Optional<Policy> findById(Long id);
    Policy save(Policy policy);
}
