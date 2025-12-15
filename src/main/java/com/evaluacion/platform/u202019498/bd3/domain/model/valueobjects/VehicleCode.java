package com.evaluacion.platform.u202019498.bd3.domain.model.valueobjects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;

import java.util.UUID;

@Embeddable
@Getter
public class VehicleCode {
    @Column(name = "vehicle_code", nullable = false, length = 36)
    private String value;

    protected VehicleCode() {
    }

    private VehicleCode(String value) {
        this.value = value;
    }

    public static VehicleCode of(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Vehicle code cannot be null or empty");
        }
        try {
            UUID.fromString(value);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Vehicle code must be a valid UUID", e);
        }
        return new VehicleCode(value);
    }
}

