package com.dongwook.registration.dto;

import com.dongwook.registration.domain.Classroom;
import com.dongwook.registration.domain.CourseCode;
import com.dongwook.registration.domain.Instructor;
import com.dongwook.registration.entity.SectionEntity;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class SectionResponse {

    private Long id;
    private CourseCode course;
    private int period;
    private String time;
    private Instructor instructor;
    private Classroom classroom;
    private long enrolledCount;
    private int capacity;

    public static SectionResponse from(SectionEntity entity, long enrolledCount) {
        return SectionResponse.builder()
                .id(entity.getId())
                .course(entity.getCourseCode())
                .period(entity.getPeriod())
                .time(com.dongwook.registration.domain.SectionPeriods.timeString(entity.getPeriod()))
                .instructor(entity.getInstructor())
                .classroom(entity.getClassroom())
                .enrolledCount(enrolledCount)
                .capacity(SectionEntity.CAPACITY)
                .build();
    }
}
