package com.empresa.polizas.policy.application.port.out;

public interface CoreEditionPort {
    void sendPolicyUpdateEvent(Long policyId);
}
