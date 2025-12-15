package com.evaluacion.platform.u202019498.bd2.interfaces.rest.transform;

import com.evaluacion.platform.u202019498.bd2.domain.model.aggregates.InspectionRecord;
import com.evaluacion.platform.u202019498.bd2.interfaces.rest.resources.InspectionRecordResource;

public class InspectionRecordAssembler {
    public static InspectionRecordResource toResource(InspectionRecord inspectionRecord) {
        return InspectionRecordResource.fromDomain(inspectionRecord);
    }
}

