package com.empresa.polizas.policy.infrastructure.adapters.out.core;

import com.empresa.polizas.policy.application.port.out.CoreEditionPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Component
public class CoreMockAdapter implements CoreEditionPort {
    private static final Logger log = LoggerFactory.getLogger(CoreMockAdapter.class);
    private final RestClient restClient;
    private final String apiKey;

    public CoreMockAdapter(
            @Value("${app.integrations.core-mock.base-url}") String coreBaseUrl,
            @Value("${app.security.api-key}") String apiKey
    ) {
        this.restClient = RestClient.builder().baseUrl(coreBaseUrl).build();
        this.apiKey = apiKey;
    }

    @Override
    public void sendPolicyUpdateEvent(Long policyId) {
        // Adapter de salida: mantiene aislada la forma de integracion con CORE.
        restClient.post()
                .uri("/core-mock/evento")
                .header("x-api-key", apiKey)
                .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .body(Map.of("evento", "ACTUALIZACION", "polizaId", policyId))
                .retrieve()
                .toBodilessEntity();
        log.info("Evento ACTUALIZACION enviado a CORE mock para poliza={}", policyId);
    }
}
