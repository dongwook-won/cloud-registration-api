package com.dongwook.registration.domain;

public enum CourseCode {
    CS100(4, Standing.FRESHMAN, null),
    CS200(4, Standing.SOPHOMORE, null),
    CS300(4, Standing.JUNIOR, Major.CS),
    CS400(4, Standing.JUNIOR, Major.CS),
    CS442(3, Standing.JUNIOR, null),
    PHY100(5, Standing.FRESHMAN, null),
    PHY200(5, Standing.SOPHOMORE, null),
    ECE300(4, Standing.JUNIOR, Major.ECE),
    ECE400(4, Standing.SENIOR, Major.ECE),
    CCD(4, Standing.FRESHMAN, null),
    HST(3, Standing.FRESHMAN, null);

    private final int credits;
    private final Standing minStanding;
    private final Major majorOnly;

    CourseCode(int credits, Standing minStanding, Major majorOnly) {
        this.credits = credits;
        this.minStanding = minStanding;
        this.majorOnly = majorOnly;
    }

    public int getCredits() {
        return credits;
    }

    public Standing getMinStanding() {
        return minStanding;
    }

    public Major getMajorOnly() {
        return majorOnly;
    }

    public static CourseCode fromString(String value) {
        if (value == null) {
            return null;
        }
        try {
            return CourseCode.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException ex) {
            return null;
        }
    }
}
