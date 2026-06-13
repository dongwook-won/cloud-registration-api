package com.dongwook.registration.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class TuitionReportLine {

    private Long studentId;
    private String studentName;
    private String studentType;
    private int creditsEnrolled;
    private double tuitionDue;
}
