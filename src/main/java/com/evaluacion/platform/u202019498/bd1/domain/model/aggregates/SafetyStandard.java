package com.evaluacion.platform.u202019498.bd1.domain.model.aggregates;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

@Entity
@Table(name = "safety_standards")
@Getter
public class SafetyStandard {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String infrastructureType;

    @NotBlank
    @Column(nullable = false)
    private String parameter;

    @NotNull
    @Column(nullable = false)
    private Double minAcceptableValue;

    @NotNull
    @Column(nullable = false)
    private Double maxAcceptableValue;

    protected SafetyStandard() {
    }

    public SafetyStandard(String infrastructureType, String parameter,
                         Double minAcceptableValue, Double maxAcceptableValue) {
        this.infrastructureType = infrastructureType;
        this.parameter = parameter;
        this.minAcceptableValue = minAcceptableValue;
        this.maxAcceptableValue = maxAcceptableValue;
    }

    public boolean isValueOutOfRange(Double measuredValue) {
        return measuredValue < minAcceptableValue || measuredValue > maxAcceptableValue;
    }

    public double getRange() {
        return maxAcceptableValue - minAcceptableValue;
    }

    public double getDeviationPercentage(Double measuredValue) {
        double range = getRange();
        if (range == 0) return 0;
        
        double deviation;
        if (measuredValue < minAcceptableValue) {
            deviation = minAcceptableValue - measuredValue;
        } else if (measuredValue > maxAcceptableValue) {
            deviation = measuredValue - maxAcceptableValue;
        } else {
            return 0;
        }
        
        return (deviation / range) * 100;
    }
}

