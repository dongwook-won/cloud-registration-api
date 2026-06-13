package com.dongwook.registration.dto;

import com.dongwook.registration.domain.Major;
import com.dongwook.registration.domain.StudentType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateStudentRequest {

    @NotNull
    private StudentType studentType;

    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    @NotNull
    private LocalDate dateOfBirth;

    @NotNull
    private Major major;

    @Min(0)
    private int creditsCompleted;

    @Min(0)
    private Integer scholarship;

    private String triState;

    private Boolean studyAbroad;
}
