package com.evaluacion.platform.u202019498.bd3.application.listeners;

import com.evaluacion.platform.u202019498.bd2.domain.model.events.MaintenanceTaskRequiredEvent;
import com.evaluacion.platform.u202019498.bd3.application.services.MaintenanceTaskService;
import com.evaluacion.platform.u202019498.bd3.domain.model.enums.TaskPriority;
import com.evaluacion.platform.u202019498.bd3.domain.model.valueobjects.VehicleCode;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class MaintenanceTaskRequiredEventHandler {
    private final MaintenanceTaskService maintenanceTaskService;

    @Async
    @EventListener
    @Transactional
    public void handle(MaintenanceTaskRequiredEvent event) {
        // Calcular el porcentaje de desviación del rango permitido
        double range = event.maxAcceptableValue() - event.minAcceptableValue();
        double deviation;
        
        if (event.measuredValue() < event.minAcceptableValue()) {
            deviation = event.minAcceptableValue() - event.measuredValue();
        } else {
            deviation = event.measuredValue() - event.maxAcceptableValue();
        }
        
        double deviationPercentage = (deviation / range) * 100;
        
        // Determinar prioridad: HIGH si >10%, MEDIUM si <=10%
        TaskPriority priority = deviationPercentage > 10.0 ? TaskPriority.HIGH : TaskPriority.MEDIUM;
        
        // Calcular dueDate: inspectedAt + 3 días
        LocalDate dueDate = event.inspectedAt().toLocalDate().plusDays(3);
        
        // Crear descripción
        String description = String.format(
            "Maintenance required for parameter %s. Measured value: %.2f (acceptable range: %.2f - %.2f). Deviation: %.2f%%",
            event.parameter(),
            event.measuredValue(),
            event.minAcceptableValue(),
            event.maxAcceptableValue(),
            deviationPercentage
        );
        
        // Convertir VehicleCode de bd2 a VehicleCode de bd3
        VehicleCode vehicleCode = VehicleCode.of(event.vehicleCode().getValue());
        
        // Crear la tarea de mantenimiento
        maintenanceTaskService.createMaintenanceTask(
            vehicleCode,
            event.parameter(),
            description,
            priority,
            dueDate
        );
    }
}

