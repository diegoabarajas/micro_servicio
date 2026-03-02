package com.empresa.polizas.policy.infrastructure.adapters.out.events;

import com.empresa.polizas.events.PolicyEvent;
import com.empresa.polizas.events.PolicyEventType;
import com.empresa.polizas.policy.application.port.out.DomainEventPublisherPort;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class KafkaPolicyEventPublisher implements DomainEventPublisherPort {
    private final KafkaTemplate<String, PolicyEvent> kafkaTemplate;
    private final String topic;

    public KafkaPolicyEventPublisher(
            KafkaTemplate<String, PolicyEvent> kafkaTemplate,
            @Value("${app.kafka.policy-topic}") String topic
    ) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    @Override
    public void publishPolicyEvent(Long policyId, PolicyEventType eventType) {
        PolicyEvent event = new PolicyEvent(policyId, eventType, Instant.now(), "policy-service");
        kafkaTemplate.send(topic, String.valueOf(policyId), event);
    }
}
