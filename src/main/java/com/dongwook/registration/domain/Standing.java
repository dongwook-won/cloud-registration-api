package com.dongwook.registration.domain;

public enum Standing {
    FRESHMAN,
    SOPHOMORE,
    JUNIOR,
    SENIOR;

    public static Standing fromCreditsCompleted(int creditsCompleted) {
        if (creditsCompleted >= 90) {
            return SENIOR;
        }
        if (creditsCompleted >= 60) {
            return JUNIOR;
        }
        if (creditsCompleted >= 30) {
            return SOPHOMORE;
        }
        return FRESHMAN;
    }

    public boolean meetsMinimum(Standing required) {
        return ordinal() >= required.ordinal();
    }
}
