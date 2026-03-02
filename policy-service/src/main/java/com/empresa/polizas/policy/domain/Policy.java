package com.empresa.polizas.policy.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

public class Policy {
    private Long id;
    private PolicyType type;
    private PolicyStatus status;
    private LocalDate startDate;
    private LocalDate endDate;
    private int termMonths;
    private BigDecimal monthlyRent;
    private BigDecimal premium;

    public void renew(BigDecimal ipcRate) {
        if (this.status == PolicyStatus.CANCELADA) {
            throw new IllegalStateException("No se puede renovar una poliza cancelada");
        }
        BigDecimal factor = BigDecimal.ONE.add(ipcRate);
        this.monthlyRent = this.monthlyRent.multiply(factor).setScale(2, RoundingMode.HALF_UP);
        this.premium = this.monthlyRent.multiply(BigDecimal.valueOf(this.termMonths)).setScale(2, RoundingMode.HALF_UP);
        this.startDate = this.endDate.plusDays(1);
        this.endDate = this.startDate.plusMonths(this.termMonths).minusDays(1);
        this.status = PolicyStatus.RENOVADA;
    }

    public void cancel() {
        this.status = PolicyStatus.CANCELADA;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public PolicyType getType() {
        return type;
    }

    public void setType(PolicyType type) {
        this.type = type;
    }

    public PolicyStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyStatus status) {
        this.status = status;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public int getTermMonths() {
        return termMonths;
    }

    public void setTermMonths(int termMonths) {
        this.termMonths = termMonths;
    }

    public BigDecimal getMonthlyRent() {
        return monthlyRent;
    }

    public void setMonthlyRent(BigDecimal monthlyRent) {
        this.monthlyRent = monthlyRent;
    }

    public BigDecimal getPremium() {
        return premium;
    }

    public void setPremium(BigDecimal premium) {
        this.premium = premium;
    }
}
