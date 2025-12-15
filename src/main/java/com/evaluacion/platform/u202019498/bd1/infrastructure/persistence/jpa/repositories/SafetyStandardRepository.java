package com.evaluacion.platform.u202019498.bd1.infrastructure.persistence.jpa.repositories;

import com.evaluacion.platform.u202019498.bd1.domain.model.aggregates.SafetyStandard;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SafetyStandardRepository extends JpaRepository<SafetyStandard, Long> {
    Optional<SafetyStandard> findByInfrastructureTypeAndParameter(String infrastructureType, String parameter);
}

