package com.dongwook.registration.entity;

import com.dongwook.registration.domain.Classroom;
import com.dongwook.registration.domain.CourseCode;
import com.dongwook.registration.domain.Instructor;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
        name = "sections",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_section_course_period",
                columnNames = {"course_code", "period"}
        )
)
@Getter
@Setter
@NoArgsConstructor
public class SectionEntity {

    public static final int CAPACITY = 4;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "course_code", nullable = false, length = 20)
    private CourseCode courseCode;

    @Column(nullable = false)
    private int period;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Instructor instructor;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Classroom classroom;
}
