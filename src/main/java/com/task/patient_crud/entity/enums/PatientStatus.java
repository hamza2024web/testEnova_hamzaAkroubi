package com.task.patient_crud.entity.enums;

public enum PatientStatus {
    ACTIVE,
    SUSPENDED;

    public boolean isActive() {
        return this == ACTIVE;
    }
}
