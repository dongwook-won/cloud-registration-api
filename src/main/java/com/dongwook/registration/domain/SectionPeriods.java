package com.dongwook.registration.domain;

public final class SectionPeriods {

    private static final String[] START_TIMES = {
            "8:30", "10:20", "12:10", "14:00", "15:50", "17:40"
    };

    private SectionPeriods() {
    }

    public static void validatePeriod(int period) {
        if (period < 1 || period > 6) {
            throw new com.dongwook.registration.exception.ValidationException(
                    "INVALID: period " + period + " does not exist.");
        }
    }

    public static String timeString(int period) {
        validatePeriod(period);
        return START_TIMES[period - 1];
    }
}
