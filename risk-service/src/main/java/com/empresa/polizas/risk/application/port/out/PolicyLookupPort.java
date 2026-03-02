package com.empresa.polizas.risk.application.port.out;

public interface PolicyLookupPort {
    PolicySnapshot getPolicy(Long policyId);

    record PolicySnapshot(Long id, String tipo, String estado) {
    }
}
