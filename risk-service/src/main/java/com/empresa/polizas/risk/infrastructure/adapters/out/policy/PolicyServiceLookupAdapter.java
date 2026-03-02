package com.empresa.polizas.risk.infrastructure.adapters.out.policy;

import com.empresa.polizas.risk.application.port.out.PolicyLookupPort;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class PolicyServiceLookupAdapter implements PolicyLookupPort {
    private final RestClient restClient;
    private final String apiKey;

    public PolicyServiceLookupAdapter(
            @Value("${app.integrations.policy-service.base-url}") String policyBaseUrl,
            @Value("${app.security.api-key}") String apiKey
    ) {
        this.restClient = RestClient.builder().baseUrl(policyBaseUrl).build();
        this.apiKey = apiKey;
    }

    @Override
    public PolicySnapshot getPolicy(Long policyId) {
        PolicyInternalResponse response = restClient.get()
                .uri("/polizas/internal/{id}", policyId)
                .header("x-api-key", apiKey)
                .retrieve()
                .body(PolicyInternalResponse.class);
        if (response == null) {
            throw new IllegalStateException("No fue posible consultar la poliza");
        }
        return new PolicySnapshot(response.id(), response.tipo(), response.estado());
    }

    private record PolicyInternalResponse(Long id, String tipo, String estado) {
    }
}
