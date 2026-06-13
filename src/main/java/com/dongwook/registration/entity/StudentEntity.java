package com.dongwook.registration.entity;

import com.dongwook.registration.domain.Major;
import com.dongwook.registration.domain.StudentType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.time.LocalDate;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
        name = "students",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_student_profile",
                columnNames = {"first_name", "last_name", "date_of_birth"}
        )
)
@Getter
@Setter
@NoArgsConstructor
public class StudentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String firstName;

    @Column(nullable = false, length = 100)
    private String lastName;

    @Column(nullable = false)
    private LocalDate dateOfBirth;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Major major;

    @Column(nullable = false)
    private int creditsCompleted;

    @Enumerated(EnumType.STRING)
    @Column(name = "student_type", nullable = false, length = 30)
    private StudentType studentType;

    @Column
    private Integer scholarship;

    @Column(name = "tri_state", length = 2)
    private String triState;

    @Column(name = "study_abroad")
    private Boolean studyAbroad;
}
