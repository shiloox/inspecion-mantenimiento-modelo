package com.evaluacion.platform.u202019498.bd3.application.acl;

import com.evaluacion.platform.u202019498.bd1.domain.model.aggregates.SafetyStandard;
import com.evaluacion.platform.u202019498.bd1.infrastructure.persistence.jpa.repositories.SafetyStandardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

// Anti-Corruption Layer: permite a bd3 acceder a SafetyStandards de bd1 sin acoplamiento directo
@Component
@RequiredArgsConstructor
public class SafetyStandardServiceACL {
    private final SafetyStandardRepository safetyStandardRepository;

    public Optional<SafetyStandard> findSafetyStandardByInfrastructureTypeAndParameter(
            String infrastructureType, String parameter) {
        return safetyStandardRepository.findByInfrastructureTypeAndParameter(infrastructureType, parameter);
    }
}

