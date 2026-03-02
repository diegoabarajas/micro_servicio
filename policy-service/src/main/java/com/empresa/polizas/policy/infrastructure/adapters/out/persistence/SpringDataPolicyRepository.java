package com.empresa.polizas.policy.infrastructure.adapters.out.persistence;

import com.empresa.polizas.policy.domain.PolicyStatus;
import com.empresa.polizas.policy.domain.PolicyType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SpringDataPolicyRepository extends JpaRepository<PolicyEntity, Long> {
    List<PolicyEntity> findByTypeAndStatus(PolicyType type, PolicyStatus status);
    List<PolicyEntity> findByType(PolicyType type);
    List<PolicyEntity> findByStatus(PolicyStatus status);
}
