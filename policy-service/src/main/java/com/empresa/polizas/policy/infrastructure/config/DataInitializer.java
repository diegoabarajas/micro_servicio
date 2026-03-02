package com.empresa.polizas.policy.infrastructure.config;

import com.empresa.polizas.policy.domain.PolicyStatus;
import com.empresa.polizas.policy.domain.PolicyType;
import com.empresa.polizas.policy.infrastructure.adapters.out.persistence.PolicyEntity;
import com.empresa.polizas.policy.infrastructure.adapters.out.persistence.SpringDataPolicyRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDate;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner seedPolicies(SpringDataPolicyRepository repository) {
        return args -> {
            if (repository.count() > 0) {
                return;
            }
            repository.save(buildPolicy(PolicyType.COLECTIVA, PolicyStatus.ACTIVA, new BigDecimal("1000000"), 12));
            repository.save(buildPolicy(PolicyType.INDIVIDUAL, PolicyStatus.ACTIVA, new BigDecimal("850000"), 12));
        };
    }

    private PolicyEntity buildPolicy(PolicyType type, PolicyStatus status, BigDecimal rent, int termMonths) {
        PolicyEntity policy = new PolicyEntity();
        policy.setType(type);
        policy.setStatus(status);
        policy.setStartDate(LocalDate.now());
        policy.setEndDate(LocalDate.now().plusMonths(termMonths).minusDays(1));
        policy.setTermMonths(termMonths);
        policy.setMonthlyRent(rent);
        policy.setPremium(rent.multiply(BigDecimal.valueOf(termMonths)));
        return policy;
    }
}
