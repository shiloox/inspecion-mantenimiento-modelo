package com.evaluacion.platform.u202019498.bd3.domain.model.enums;

public enum TaskState {
    OPEN(0),
    IN_PROGRESS(1),
    COMPLETED(2),
    CANCELLED(3);

    private final int id;

    TaskState(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }
}

