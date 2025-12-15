package com.evaluacion.platform.u202019498.bd2.infrastructure.persistence.jpa.repositories;

import com.evaluacion.platform.u202019498.bd2.domain.model.aggregates.InspectionRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.Optional;

public interface InspectionRecordRepository extends JpaRepository<InspectionRecord, Long> {
    @Query("SELECT ir FROM InspectionRecord ir WHERE ir.vehicleCode.value = :vehicleCode AND DATE(ir.inspectedAt) = :date")
    Optional<InspectionRecord> findByVehicleCodeAndDate(@Param("vehicleCode") String vehicleCode, 
                                                         @Param("date") LocalDate date);
}

