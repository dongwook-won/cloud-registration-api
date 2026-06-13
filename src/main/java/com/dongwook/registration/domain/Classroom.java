package com.dongwook.registration.domain;

public enum Classroom {
    HIL114,
    ARC103,
    BEAUD,
    TIL232,
    AB2225,
    MU302;

    public static Classroom fromString(String value) {
        if (value == null) {
            return null;
        }
        String normalized = value.trim().toUpperCase();
        for (Classroom classroom : values()) {
            if (classroom.name().equals(normalized)) {
                return classroom;
            }
        }
        return null;
    }
}
