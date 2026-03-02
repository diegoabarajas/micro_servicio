package com.empresa.polizas.risk.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RiskTest {
    @Test
    void shouldCancelRisk() {
        Risk risk = new Risk();
        risk.setStatus(RiskStatus.ACTIVO);
        risk.cancel();
        assertEquals(RiskStatus.CANCELADO, risk.getStatus());
    }
}
