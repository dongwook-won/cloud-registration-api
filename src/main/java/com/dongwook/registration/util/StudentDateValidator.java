package com.dongwook.registration.util;

import com.dongwook.registration.exception.ValidationException;
import java.time.LocalDate;
import java.time.Period;

public final class StudentDateValidator {

    private StudentDateValidator() {
    }

    public static void validateDateOfBirth(LocalDate dateOfBirth) {
        if (dateOfBirth == null) {
            throw new ValidationException("dateOfBirth is required");
        }
        if (!dateOfBirth.isBefore(LocalDate.now())) {
            throw new ValidationException(dateOfBirth + " cannot be today or a future day.");
        }
        int age = Period.between(dateOfBirth, LocalDate.now()).getYears();
        if (age < 16) {
            throw new ValidationException(dateOfBirth + " younger than 16 years old.");
        }
    }
}
