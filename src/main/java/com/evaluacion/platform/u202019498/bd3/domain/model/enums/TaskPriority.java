package com.evaluacion.platform.u202019498.bd3.domain.model.enums;

public enum TaskPriority {
    LOW(0),
    MEDIUM(1),
    HIGH(2);

    private final int id;

    TaskPriority(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }
}

