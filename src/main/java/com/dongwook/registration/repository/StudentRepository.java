package com.dongwook.registration.repository;

import com.dongwook.registration.entity.StudentEntity;
import java.time.LocalDate;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<StudentEntity, Long> {

    Optional<StudentEntity> findByFirstNameIgnoreCaseAndLastNameIgnoreCaseAndDateOfBirth(
            String firstName,
            String lastName,
            LocalDate dateOfBirth
    );

    boolean existsByFirstNameIgnoreCaseAndLastNameIgnoreCaseAndDateOfBirth(
            String firstName,
            String lastName,
            LocalDate dateOfBirth
    );
}
