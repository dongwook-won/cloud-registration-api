package com.dongwook.registration.domain;

public enum Major {
    CS,
    ECE,
    MATH,
    ITI,
    BAIT;

    public static Major fromString(String value) {
        if (value == null) {
            return null;
        }
        try {
            return Major.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException ex) {
            return null;
        }
    }
}
