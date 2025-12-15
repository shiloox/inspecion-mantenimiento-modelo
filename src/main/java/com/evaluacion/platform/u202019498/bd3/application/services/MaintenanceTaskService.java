package com.evaluacion.platform.u202019498.bd3.application.services;

import com.evaluacion.platform.u202019498.bd3.domain.model.aggregates.MaintenanceTask;
import com.evaluacion.platform.u202019498.bd3.domain.model.valueobjects.VehicleCode;
import com.evaluacion.platform.u202019498.bd3.domain.model.enums.TaskPriority;
import com.evaluacion.platform.u202019498.bd3.infrastructure.persistence.jpa.repositories.MaintenanceTaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MaintenanceTaskService {
    private final MaintenanceTaskRepository maintenanceTaskRepository;

    public List<MaintenanceTask> getAllMaintenanceTasks() {
        return maintenanceTaskRepository.findAll();
    }

    @Transactional
    public MaintenanceTask createMaintenanceTask(VehicleCode vehicleCode, String parameter, String description,
                                                 TaskPriority priority, LocalDate dueDate) {
        MaintenanceTask task = new MaintenanceTask(vehicleCode, parameter, description, priority, dueDate);
        return maintenanceTaskRepository.save(task);
    }
}

