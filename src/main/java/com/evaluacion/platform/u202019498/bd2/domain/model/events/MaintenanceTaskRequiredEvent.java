package com.evaluacion.platform.u202019498.bd2.domain.model.events;

import com.evaluacion.platform.u202019498.bd2.domain.model.valueobjects.VehicleCode;

import java.time.LocalDateTime;

public record MaintenanceTaskRequiredEvent(
    VehicleCode vehicleCode,
    String parameter,
    Double measuredValue,
    Double minAcceptableValue,
    Double maxAcceptableValue,
    LocalDateTime inspectedAt
) {
}

