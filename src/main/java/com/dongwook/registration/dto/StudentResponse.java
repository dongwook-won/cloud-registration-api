package com.dongwook.registration.dto;

import com.dongwook.registration.domain.Major;
import com.dongwook.registration.domain.Standing;
import com.dongwook.registration.domain.StudentType;
import com.dongwook.registration.entity.StudentEntity;
import java.time.LocalDate;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class StudentResponse {

    private Long id;
    private StudentType studentType;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private Major major;
    private int creditsCompleted;
    private Standing standing;
    private Integer scholarship;
    private String triState;
    private Boolean studyAbroad;

    public static StudentResponse from(StudentEntity entity) {
        return StudentResponse.builder()
                .id(entity.getId())
                .studentType(entity.getStudentType())
                .firstName(entity.getFirstName())
                .lastName(entity.getLastName())
                .dateOfBirth(entity.getDateOfBirth())
                .major(entity.getMajor())
                .creditsCompleted(entity.getCreditsCompleted())
                .standing(Standing.fromCreditsCompleted(entity.getCreditsCompleted()))
                .scholarship(entity.getScholarship())
                .triState(entity.getTriState())
                .studyAbroad(entity.getStudyAbroad())
                .build();
    }
}
