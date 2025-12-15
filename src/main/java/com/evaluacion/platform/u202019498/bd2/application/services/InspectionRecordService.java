package com.evaluacion.platform.u202019498.bd2.application.services;

import com.evaluacion.platform.u202019498.bd2.domain.model.aggregates.InspectionRecord;
import com.evaluacion.platform.u202019498.bd2.domain.model.events.MaintenanceTaskRequiredEvent;
import com.evaluacion.platform.u202019498.bd2.domain.model.valueobjects.VehicleCode;
import com.evaluacion.platform.u202019498.bd2.infrastructure.persistence.jpa.repositories.InspectionRecordRepository;
import com.evaluacion.platform.u202019498.bd1.domain.model.aggregates.SafetyStandard;
import com.evaluacion.platform.u202019498.bd1.infrastructure.persistence.jpa.repositories.SafetyStandardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class InspectionRecordService {
    private final InspectionRecordRepository inspectionRecordRepository;
    private final SafetyStandardRepository safetyStandardRepository;

    @Transactional
    public InspectionRecord createInspectionRecord(String vehicleCodeValue, String infrastructureType, 
                                                  String parameter, Double measuredValue, 
                                                  LocalDateTime inspectedAt) {
        if (inspectedAt.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Inspected date cannot be in the future");
        }

        VehicleCode vehicleCode = VehicleCode.of(vehicleCodeValue);
        // Validar no duplicar por día
        LocalDate inspectionDate = inspectedAt.toLocalDate();
        if (inspectionRecordRepository.findByVehicleCodeAndDate(
                vehicleCode.getValue(), inspectionDate).isPresent()) {
            throw new IllegalArgumentException("An inspection record with the same vehicle code already exists for this date");
        }

        SafetyStandard safetyStandard = safetyStandardRepository
                .findByInfrastructureTypeAndParameter(infrastructureType, parameter)
                .orElseThrow(() -> new IllegalArgumentException("Safety standard not found for infrastructure type and parameter"));

        InspectionRecord inspectionRecord = new InspectionRecord(vehicleCode, infrastructureType, parameter, 
                                                                 measuredValue, inspectedAt);

        boolean outOfRange = safetyStandard.isValueOutOfRange(measuredValue);

        // Si está fuera del rango: FLAGGED, sino: ACCEPTED
        if (outOfRange) {
            inspectionRecord.markAsFlagged();
        } else {
            inspectionRecord.markAsAccepted();
        }

        InspectionRecord saved = inspectionRecordRepository.save(inspectionRecord);
        
        // Emitir evento si está fuera del rango
        if (outOfRange && saved.getId() != null) {
            saved.addDomainEvent(new MaintenanceTaskRequiredEvent(
                    saved.getVehicleCode(),
                    saved.getParameter(),
                    saved.getMeasuredValue(),
                    safetyStandard.getMinAcceptableValue(),
                    safetyStandard.getMaxAcceptableValue(),
                    saved.getInspectedAt()
            ));
            return inspectionRecordRepository.save(saved);
        }

        return saved;
    }
}

