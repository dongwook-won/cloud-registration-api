package com.dongwook.registration.domain;

import com.dongwook.registration.entity.StudentEntity;

public final class TuitionCalculator {

    private static final int FULL_TIME_CREDITS = 12;
    private static final int EXCESS_CREDITS_THRESHOLD = 16;
    private static final int SCHOLARSHIP_MAX = 10000;

    private static final double RESIDENT_TUITION_FT = 14933;
    private static final double UNIV_FEE_FT = 3891;
    private static final double RESIDENT_CREDIT_RATE = 482;
    private static final double FEE_PT_RATE = 0.5;

    private static final double NON_RESIDENT_TUITION_FT = 35758;
    private static final double NON_RESIDENT_CREDIT_RATE = 1162;

    private static final double NY_DISCOUNT = 4000;
    private static final double CT_DISCOUNT = 5000;

    private static final double INTERNATIONAL_ADMIN_FEE = 500;
    private static final double INTERNATIONAL_HEALTH = 2650;

    private TuitionCalculator() {
    }

    public static double calculate(StudentEntity student, int creditsEnrolled) {
        return switch (student.getStudentType()) {
            case RESIDENT -> residentTuition(student, creditsEnrolled);
            case NON_RESIDENT -> nonResidentTuition(creditsEnrolled);
            case TRI_STATE -> triStateTuition(student, creditsEnrolled);
            case INTERNATIONAL -> internationalTuition(student, creditsEnrolled);
        };
    }

    private static double residentTuition(StudentEntity student, int creditsEnrolled) {
        double tuition;
        if (creditsEnrolled >= FULL_TIME_CREDITS) {
            tuition = RESIDENT_TUITION_FT + UNIV_FEE_FT;
            if (creditsEnrolled > EXCESS_CREDITS_THRESHOLD) {
                tuition += RESIDENT_CREDIT_RATE * (creditsEnrolled - EXCESS_CREDITS_THRESHOLD);
            }
            int scholarship = student.getScholarship() == null ? 0 : student.getScholarship();
            tuition -= Math.min(scholarship, SCHOLARSHIP_MAX);
        } else {
            tuition = RESIDENT_CREDIT_RATE * creditsEnrolled + UNIV_FEE_FT * FEE_PT_RATE;
        }
        return tuition;
    }

    private static double nonResidentTuition(int creditsEnrolled) {
        if (creditsEnrolled >= FULL_TIME_CREDITS) {
            double tuition = NON_RESIDENT_TUITION_FT + UNIV_FEE_FT;
            if (creditsEnrolled > EXCESS_CREDITS_THRESHOLD) {
                tuition += NON_RESIDENT_CREDIT_RATE * (creditsEnrolled - EXCESS_CREDITS_THRESHOLD);
            }
            return tuition;
        }
        return NON_RESIDENT_CREDIT_RATE * creditsEnrolled + UNIV_FEE_FT * FEE_PT_RATE;
    }

    private static double triStateTuition(StudentEntity student, int creditsEnrolled) {
        double tuition = nonResidentTuition(creditsEnrolled);
        if (creditsEnrolled >= FULL_TIME_CREDITS) {
            if ("NY".equals(student.getTriState())) {
                tuition -= NY_DISCOUNT;
            } else if ("CT".equals(student.getTriState())) {
                tuition -= CT_DISCOUNT;
            }
        }
        return tuition;
    }

    private static double internationalTuition(StudentEntity student, int creditsEnrolled) {
        if (Boolean.TRUE.equals(student.getStudyAbroad())) {
            return UNIV_FEE_FT + INTERNATIONAL_HEALTH + INTERNATIONAL_ADMIN_FEE;
        }
        return nonResidentTuition(creditsEnrolled) + INTERNATIONAL_ADMIN_FEE + INTERNATIONAL_HEALTH;
    }
}
