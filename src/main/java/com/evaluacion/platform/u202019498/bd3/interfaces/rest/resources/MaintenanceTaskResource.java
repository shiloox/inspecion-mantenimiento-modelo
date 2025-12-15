package com.evaluacion.platform.u202019498.bd3.interfaces.rest.resources;

import com.evaluacion.platform.u202019498.bd3.domain.model.aggregates.MaintenanceTask;
import com.evaluacion.platform.u202019498.bd3.domain.model.enums.TaskPriority;
import com.evaluacion.platform.u202019498.bd3.domain.model.enums.TaskState;

import java.time.LocalDate;

public record MaintenanceTaskResource(
    Long id,
    String vehicleCode,
    String parameter,
    String description,
    TaskPriority priority,
    LocalDate dueDate,
    TaskState state
) {
    public static MaintenanceTaskResource fromDomain(MaintenanceTask maintenanceTask) {
        return new MaintenanceTaskResource(
                maintenanceTask.getId(),
                maintenanceTask.getVehicleCode().getValue(),
                maintenanceTask.getParameter(),
                maintenanceTask.getDescription(),
                maintenanceTask.getPriority(),
                maintenanceTask.getDueDate(),
                maintenanceTask.getState()
        );
    }
}

