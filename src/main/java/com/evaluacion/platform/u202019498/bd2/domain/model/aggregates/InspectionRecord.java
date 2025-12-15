package com.evaluacion.platform.u202019498.bd2.domain.model.aggregates;

import com.evaluacion.platform.u202019498.bd2.domain.model.enums.InspectionState;
import com.evaluacion.platform.u202019498.bd2.domain.model.valueobjects.VehicleCode;
import com.evaluacion.platform.u202019498.shared.domain.model.aggregates.AuditableAbstractAggregateRoot;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

import java.time.LocalDateTime;

@Entity
@Table(name = "inspection_records")
@Getter
public class InspectionRecord extends AuditableAbstractAggregateRoot<InspectionRecord> {
    @Embedded
    @AttributeOverride(name = "value", column = @Column(name = "vehicle_code"))
    private VehicleCode vehicleCode;

    @NotBlank
    @Column(nullable = false)
    private String infrastructureType;

    @NotBlank
    @Column(nullable = false)
    private String parameter;

    @NotNull
    @Column(nullable = false)
    private Double measuredValue;

    @Enumerated(EnumType.STRING)
    @NotNull
    @Column(nullable = false)
    private InspectionState state;

    @NotNull
    @Column(nullable = false)
    private LocalDateTime inspectedAt;

    protected InspectionRecord() {
    }

    public InspectionRecord(VehicleCode vehicleCode, String infrastructureType, String parameter,
                           Double measuredValue, LocalDateTime inspectedAt) {
        if (inspectedAt.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Inspected date cannot be in the future");
        }
        this.vehicleCode = vehicleCode;
        this.infrastructureType = infrastructureType;
        this.parameter = parameter;
        this.measuredValue = measuredValue;
        this.inspectedAt = inspectedAt;
        this.state = InspectionState.ACCEPTED; // Estado inicial por defecto
    }

    public void markAsFlagged() {
        this.state = InspectionState.FLAGGED;
    }

    public void markAsRejected() {
        this.state = InspectionState.REJECTED;
    }

    public void markAsAccepted() {
        this.state = InspectionState.ACCEPTED;
    }
}

