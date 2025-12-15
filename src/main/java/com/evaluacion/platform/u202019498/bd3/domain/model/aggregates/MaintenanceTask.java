package com.evaluacion.platform.u202019498.bd3.domain.model.aggregates;

import com.evaluacion.platform.u202019498.bd3.domain.model.enums.TaskPriority;
import com.evaluacion.platform.u202019498.bd3.domain.model.enums.TaskState;
import com.evaluacion.platform.u202019498.bd3.domain.model.valueobjects.VehicleCode;
import com.evaluacion.platform.u202019498.shared.domain.model.aggregates.AuditableAbstractAggregateRoot;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

import java.time.LocalDate;

@Entity
@Table(name = "maintenance_tasks")
@Getter
public class MaintenanceTask extends AuditableAbstractAggregateRoot<MaintenanceTask> {
    @Embedded
    @AttributeOverride(name = "value", column = @Column(name = "vehicle_code"))
    private VehicleCode vehicleCode;

    @NotBlank
    @Column(nullable = false)
    private String parameter;

    @NotBlank
    @Column(nullable = false)
    private String description;

    @Enumerated(EnumType.STRING)
    @NotNull
    @Column(nullable = false)
    private TaskPriority priority;

    @NotNull
    @Column(nullable = false)
    private LocalDate dueDate;

    @Enumerated(EnumType.STRING)
    @NotNull
    @Column(nullable = false)
    private TaskState state;

    protected MaintenanceTask() {
    }

    public MaintenanceTask(VehicleCode vehicleCode, String parameter, String description,
                          TaskPriority priority, LocalDate dueDate) {
        this.vehicleCode = vehicleCode;
        this.parameter = parameter;
        this.description = description;
        this.priority = priority;
        this.dueDate = dueDate;
        this.state = TaskState.OPEN; // Estado inicial por defecto
    }

    public void markAsInProgress() {
        this.state = TaskState.IN_PROGRESS;
    }

    public void markAsCompleted() {
        this.state = TaskState.COMPLETED;
    }

    public void markAsCancelled() {
        this.state = TaskState.CANCELLED;
    }
}

