package com.evaluacion.platform.u202019498.bd2.domain.model.enums;

public enum InspectionState {
    ACCEPTED(0),
    FLAGGED(1),
    REJECTED(2);

    private final int id;

    InspectionState(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }
}

