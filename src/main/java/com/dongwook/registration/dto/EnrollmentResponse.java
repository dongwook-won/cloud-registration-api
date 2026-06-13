package com.dongwook.registration.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class EnrollmentResponse {

    private Long enrollmentId;
    private Long studentId;
    private Long sectionId;
    private String message;
}
