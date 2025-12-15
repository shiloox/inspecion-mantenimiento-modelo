package com.evaluacion.platform.u202019498.bd3.interfaces.rest.transform;

import com.evaluacion.platform.u202019498.bd3.domain.model.aggregates.MaintenanceTask;
import com.evaluacion.platform.u202019498.bd3.interfaces.rest.resources.MaintenanceTaskResource;

import java.util.List;
import java.util.stream.Collectors;

public class MaintenanceTaskAssembler {
    public static MaintenanceTaskResource toResource(MaintenanceTask maintenanceTask) {
        return MaintenanceTaskResource.fromDomain(maintenanceTask);
    }

    public static List<MaintenanceTaskResource> toResourceList(List<MaintenanceTask> maintenanceTasks) {
        return maintenanceTasks.stream()
                .map(MaintenanceTaskResource::fromDomain)
                .collect(Collectors.toList());
    }
}

