package com.empresa.polizas.policy.application.port.out;

import com.empresa.polizas.events.PolicyEventType;

public interface DomainEventPublisherPort {
    void publishPolicyEvent(Long policyId, PolicyEventType eventType);
}
