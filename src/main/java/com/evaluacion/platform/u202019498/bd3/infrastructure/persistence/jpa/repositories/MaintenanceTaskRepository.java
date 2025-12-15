package com.evaluacion.platform.u202019498.bd3.infrastructure.persistence.jpa.repositories;

import com.evaluacion.platform.u202019498.bd3.domain.model.aggregates.MaintenanceTask;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MaintenanceTaskRepository extends JpaRepository<MaintenanceTask, Long> {
}

