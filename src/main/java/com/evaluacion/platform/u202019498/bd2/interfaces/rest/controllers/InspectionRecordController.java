package com.evaluacion.platform.u202019498.bd2.interfaces.rest.controllers;

import com.evaluacion.platform.u202019498.bd2.application.services.InspectionRecordService;
import com.evaluacion.platform.u202019498.bd2.domain.model.aggregates.InspectionRecord;
import com.evaluacion.platform.u202019498.bd2.interfaces.rest.resources.CreateInspectionRecordRequest;
import com.evaluacion.platform.u202019498.bd2.interfaces.rest.resources.InspectionRecordResource;
import com.evaluacion.platform.u202019498.bd2.interfaces.rest.transform.InspectionRecordAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/inspection-records")
@RequiredArgsConstructor
@Tag(name = "Inspection Records", description = "API for managing inspection records")
public class InspectionRecordController {
    private final InspectionRecordService inspectionRecordService;

    @PostMapping
    @Operation(summary = "Create an inspection record", description = "Creates a new inspection record")
    public ResponseEntity<InspectionRecordResource> createInspectionRecord(
            @Valid @RequestBody CreateInspectionRecordRequest request) {
        InspectionRecord inspectionRecord = inspectionRecordService.createInspectionRecord(
                request.vehicleCode(),
                request.infrastructureType(),
                request.parameter(),
                request.measuredValue(),
                request.inspectedAt()
        );
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(InspectionRecordAssembler.toResource(inspectionRecord));
    }
}

