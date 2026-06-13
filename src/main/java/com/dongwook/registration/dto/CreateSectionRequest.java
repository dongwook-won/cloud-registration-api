package com.dongwook.registration.dto;

import com.dongwook.registration.domain.Classroom;
import com.dongwook.registration.domain.CourseCode;
import com.dongwook.registration.domain.Instructor;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateSectionRequest {

    @NotNull
    private CourseCode course;

    @Min(1)
    @Max(6)
    private int period;

    @NotNull
    private Instructor instructor;

    @NotNull
    private Classroom classroom;
}
