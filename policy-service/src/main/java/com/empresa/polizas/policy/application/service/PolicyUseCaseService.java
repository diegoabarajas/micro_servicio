package com.empresa.polizas.policy.application.service;

import com.empresa.polizas.events.PolicyEventType;
import com.empresa.polizas.policy.application.port.out.CoreEditionPort;
import com.empresa.polizas.policy.application.port.out.DomainEventPublisherPort;
import com.empresa.polizas.policy.application.port.out.PolicyRepositoryPort;
import com.empresa.polizas.policy.domain.Policy;
import com.empresa.polizas.policy.domain.PolicyStatus;
import com.empresa.polizas.policy.domain.PolicyType;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class PolicyUseCaseService {
    private final PolicyRepositoryPort policyRepositoryPort;
    private final CoreEditionPort coreEditionPort;
    private final DomainEventPublisherPort domainEventPublisherPort;
    private final BigDecimal ipcRate;

    public PolicyUseCaseService(
            PolicyRepositoryPort policyRepositoryPort,
            CoreEditionPort coreEditionPort,
            DomainEventPublisherPort domainEventPublisherPort,
            @Value("${app.business.ipc-rate}") BigDecimal ipcRate
    ) {
        this.policyRepositoryPort = policyRepositoryPort;
        this.coreEditionPort = coreEditionPort;
        this.domainEventPublisherPort = domainEventPublisherPort;
        this.ipcRate = ipcRate;
    }

    @Transactional(readOnly = true)
    public List<Policy> listPolicies(PolicyType type, PolicyStatus status) {
        return policyRepositoryPort.findAllByFilters(type, status);
    }

    @Transactional(readOnly = true)
    public Policy getById(Long id) {
        return policyRepositoryPort.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Poliza no encontrada"));
    }

    @Transactional
    public Policy renew(Long id) {
        Policy policy = getById(id);
        policy.renew(ipcRate);
        Policy saved = policyRepositoryPort.save(policy);
        coreEditionPort.sendPolicyUpdateEvent(saved.getId());
        domainEventPublisherPort.publishPolicyEvent(saved.getId(), PolicyEventType.POLICY_RENEWED);
        return saved;
    }

    @Transactional
    public Policy cancel(Long id) {
        Policy policy = getById(id);
        policy.cancel();
        Policy saved = policyRepositoryPort.save(policy);
        coreEditionPort.sendPolicyUpdateEvent(saved.getId());
        domainEventPublisherPort.publishPolicyEvent(saved.getId(), PolicyEventType.POLICY_CANCELLED);
        return saved;
    }
}
