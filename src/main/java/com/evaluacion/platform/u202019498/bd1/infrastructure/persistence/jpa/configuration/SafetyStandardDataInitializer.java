package com.evaluacion.platform.u202019498.bd1.infrastructure.persistence.jpa.configuration;

import com.evaluacion.platform.u202019498.bd1.domain.model.aggregates.SafetyStandard;
import com.evaluacion.platform.u202019498.bd1.infrastructure.persistence.jpa.repositories.SafetyStandardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SafetyStandardDataInitializer {
    private final SafetyStandardRepository safetyStandardRepository;

    @EventListener(ApplicationReadyEvent.class)
    public void initializeSafetyStandards() {
        if (safetyStandardRepository.count() == 0) {
            safetyStandardRepository.save(new SafetyStandard("TRACK", "rail_alignment", -2.0, 2.0));
            safetyStandardRepository.save(new SafetyStandard("TRACK", "gauge_width", 1433.0, 1437.0));
            safetyStandardRepository.save(new SafetyStandard("SWITCH", "point_position", 0.0, 5.0));
            safetyStandardRepository.save(new SafetyStandard("BRIDGE", "vibration_level", 0.0, 1.5));
        }
    }
}

