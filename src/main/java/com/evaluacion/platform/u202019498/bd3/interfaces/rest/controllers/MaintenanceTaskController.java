package com.evaluacion.platform.u202019498.bd3.interfaces.rest.controllers;

import com.evaluacion.platform.u202019498.bd3.application.services.MaintenanceTaskService;
import com.evaluacion.platform.u202019498.bd3.domain.model.aggregates.MaintenanceTask;
import com.evaluacion.platform.u202019498.bd3.interfaces.rest.resources.MaintenanceTaskResource;
import com.evaluacion.platform.u202019498.bd3.interfaces.rest.transform.MaintenanceTaskAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/maintenance-tasks")
@RequiredArgsConstructor
@Tag(name = "Maintenance Tasks", description = "API for managing maintenance tasks")
public class MaintenanceTaskController {
    private final MaintenanceTaskService maintenanceTaskService;

    @GetMapping
    @Operation(summary = "Get all maintenance tasks", description = "Retrieves all maintenance tasks")
    public ResponseEntity<List<MaintenanceTaskResource>> getAllMaintenanceTasks() {
        List<MaintenanceTask> tasks = maintenanceTaskService.getAllMaintenanceTasks();
        return ResponseEntity.ok(MaintenanceTaskAssembler.toResourceList(tasks));
    }
}

