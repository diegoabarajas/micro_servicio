package com.empresa.polizas.events;

import java.time.Instant;

public class PolicyEvent {
    private Long policyId;
    private PolicyEventType eventType;
    private Instant occurredAt;
    private String sourceService;

    public PolicyEvent() {
    }

    public PolicyEvent(Long policyId, PolicyEventType eventType, Instant occurredAt, String sourceService) {
        this.policyId = policyId;
        this.eventType = eventType;
        this.occurredAt = occurredAt;
        this.sourceService = sourceService;
    }

    public Long getPolicyId() {
        return policyId;
    }

    public void setPolicyId(Long policyId) {
        this.policyId = policyId;
    }

    public PolicyEventType getEventType() {
        return eventType;
    }

    public void setEventType(PolicyEventType eventType) {
        this.eventType = eventType;
    }

    public Instant getOccurredAt() {
        return occurredAt;
    }

    public void setOccurredAt(Instant occurredAt) {
        this.occurredAt = occurredAt;
    }

    public String getSourceService() {
        return sourceService;
    }

    public void setSourceService(String sourceService) {
        this.sourceService = sourceService;
    }
}
