package com.empresa.polizas.risk.infrastructure.adapters.out.persistence;

import com.empresa.polizas.risk.domain.RiskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SpringDataRiskRepository extends JpaRepository<RiskEntity, Long> {
    List<RiskEntity> findByPolicyId(Long policyId);
    long countByPolicyIdAndStatus(Long policyId, RiskStatus status);

    @Modifying
    @Query("update RiskEntity r set r.status = 'CANCELADO' where r.policyId = :policyId")
    void cancelAllByPolicyId(@Param("policyId") Long policyId);
}
