package com.evaluacion.platform.u202019498.bd2.interfaces.rest.resources;

import com.evaluacion.platform.u202019498.bd2.domain.model.aggregates.InspectionRecord;
import com.evaluacion.platform.u202019498.bd2.domain.model.enums.InspectionState;

import java.time.LocalDateTime;

public record InspectionRecordResource(
    Long id,
    String vehicleCode,
    String infrastructureType,
    String parameter,
    Double measuredValue,
    InspectionState state,
    LocalDateTime inspectedAt
) {
    public static InspectionRecordResource fromDomain(InspectionRecord inspectionRecord) {
        return new InspectionRecordResource(
                inspectionRecord.getId(),
                inspectionRecord.getVehicleCode().getValue(),
                inspectionRecord.getInfrastructureType(),
                inspectionRecord.getParameter(),
                inspectionRecord.getMeasuredValue(),
                inspectionRecord.getState(),
                inspectionRecord.getInspectedAt()
        );
    }
}

