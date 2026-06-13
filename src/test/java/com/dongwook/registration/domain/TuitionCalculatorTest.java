package com.dongwook.registration.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.dongwook.registration.entity.StudentEntity;
import org.junit.jupiter.api.Test;

class TuitionCalculatorTest {

    @Test
    void residentFullTimeTuition() {
        StudentEntity student = resident(60, 0);
        assertEquals(19788.0, TuitionCalculator.calculate(student, 18), 0.01);
    }

    @Test
    void residentFullTimeWithScholarship() {
        StudentEntity student = resident(65, 10000);
        assertEquals(9788.0, TuitionCalculator.calculate(student, 18), 0.01);
    }

    @Test
    void residentPartTimeTuition() {
        StudentEntity student = resident(30, 0);
        assertEquals(6283.5, TuitionCalculator.calculate(student, 9), 0.01);
    }

    private StudentEntity resident(int creditsCompleted, int scholarship) {
        StudentEntity student = new StudentEntity();
        student.setStudentType(StudentType.RESIDENT);
        student.setCreditsCompleted(creditsCompleted);
        student.setScholarship(scholarship);
        return student;
    }
}
