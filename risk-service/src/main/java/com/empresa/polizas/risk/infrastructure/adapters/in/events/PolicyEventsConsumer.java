package com.empresa.polizas.risk.infrastructure.adapters.in.events;

import com.empresa.polizas.events.PolicyEvent;
import com.empresa.polizas.events.PolicyEventType;
import com.empresa.polizas.risk.application.service.RiskUseCaseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class PolicyEventsConsumer {
    private static final Logger log = LoggerFactory.getLogger(PolicyEventsConsumer.class);
    private final RiskUseCaseService riskUseCaseService;

    public PolicyEventsConsumer(RiskUseCaseService riskUseCaseService) {
        this.riskUseCaseService = riskUseCaseService;
    }

    @KafkaListener(topics = "${app.kafka.policy-topic}", groupId = "${spring.application.name}")
    public void consume(PolicyEvent event) {
        // EDA: reaccion asincrona a eventos de cambios de estado de polizas.
        if (event.getEventType() == PolicyEventType.POLICY_CANCELLED) {
            riskUseCaseService.cancelAllByPolicy(event.getPolicyId());
            log.info("Cancelacion en cascada aplicada para policyId={}", event.getPolicyId());
        }
    }
}
