package com.empresa.polizas.policy.domain;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PolicyTest {

    @Test
    void shouldRenewPolicyAndRecalculateValues() {
        Policy policy = new Policy();
        policy.setStatus(PolicyStatus.ACTIVA);
        policy.setStartDate(LocalDate.of(2026, 1, 1));
        policy.setEndDate(LocalDate.of(2026, 12, 31));
        policy.setTermMonths(12);
        policy.setMonthlyRent(new BigDecimal("1000000"));

        policy.renew(new BigDecimal("0.10"));

        assertEquals(PolicyStatus.RENOVADA, policy.getStatus());
        assertEquals(new BigDecimal("1100000.00"), policy.getMonthlyRent());
        assertEquals(new BigDecimal("13200000.00"), policy.getPremium());
    }

    @Test
    void shouldNotRenewCancelledPolicy() {
        Policy policy = new Policy();
        policy.setStatus(PolicyStatus.CANCELADA);
        assertThrows(IllegalStateException.class, () -> policy.renew(new BigDecimal("0.10")));
    }
}
