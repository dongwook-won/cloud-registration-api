package com.dongwook.registration.domain;

public enum Instructor {
    PATEL,
    LIM,
    ZIMNES,
    HARPER,
    KAUR,
    TAYLOR,
    RAMESH,
    CERAVOLO,
    BROWN;

    public static Instructor fromString(String value) {
        if (value == null) {
            return null;
        }
        try {
            return Instructor.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException ex) {
            return null;
        }
    }
}
