package com.empresa.polizas.notification.infrastructure.events;

import com.empresa.polizas.events.PolicyEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class PolicyEventsNotificationConsumer {
    private static final Logger log = LoggerFactory.getLogger(PolicyEventsNotificationConsumer.class);

    @KafkaListener(topics = "${app.kafka.policy-topic}", groupId = "${spring.application.name}")
    public void consume(PolicyEvent event) {
        // Simula envio de notificaciones (correo/SMS) ante renovacion o cancelacion.
        log.info("Notificacion generada para policyId={}, evento={}", event.getPolicyId(), event.getEventType());
    }
}
