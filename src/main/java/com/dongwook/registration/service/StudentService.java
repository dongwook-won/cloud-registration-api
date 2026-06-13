package com.dongwook.registration.service;

import com.dongwook.registration.domain.StudentType;
import com.dongwook.registration.dto.CreateStudentRequest;
import com.dongwook.registration.dto.StudentResponse;
import com.dongwook.registration.entity.StudentEntity;
import com.dongwook.registration.exception.ResourceNotFoundException;
import com.dongwook.registration.exception.ValidationException;
import com.dongwook.registration.repository.EnrollmentRepository;
import com.dongwook.registration.repository.StudentRepository;
import com.dongwook.registration.util.StudentDateValidator;
import java.util.Comparator;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final EnrollmentRepository enrollmentRepository;

    @Transactional
    public StudentResponse createStudent(CreateStudentRequest request) {
        StudentDateValidator.validateDateOfBirth(request.getDateOfBirth());

        if (request.getCreditsCompleted() < 0) {
            throw new ValidationException("INVALID: " + request.getCreditsCompleted() + " credit is negative!");
        }

        validateTypeSpecificFields(request);

        if (studentRepository.existsByFirstNameIgnoreCaseAndLastNameIgnoreCaseAndDateOfBirth(
                request.getFirstName(), request.getLastName(), request.getDateOfBirth())) {
            throw new ValidationException("[" + request.getFirstName() + " " + request.getLastName()
                    + " " + request.getDateOfBirth() + "] student is already in the list.");
        }

        StudentEntity entity = new StudentEntity();
        entity.setFirstName(request.getFirstName().trim());
        entity.setLastName(request.getLastName().trim());
        entity.setDateOfBirth(request.getDateOfBirth());
        entity.setMajor(request.getMajor());
        entity.setCreditsCompleted(request.getCreditsCompleted());
        entity.setStudentType(request.getStudentType());
        entity.setScholarship(request.getScholarship());
        entity.setTriState(request.getTriState());
        entity.setStudyAbroad(request.getStudyAbroad());

        return StudentResponse.from(studentRepository.save(entity));
    }

    @Transactional(readOnly = true)
    public List<StudentResponse> listStudents() {
        return studentRepository.findAll().stream()
                .sorted(Comparator
                        .comparing(StudentEntity::getLastName, String.CASE_INSENSITIVE_ORDER)
                        .thenComparing(StudentEntity::getFirstName, String.CASE_INSENSITIVE_ORDER)
                        .thenComparing(StudentEntity::getDateOfBirth))
                .map(StudentResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public StudentResponse getStudent(Long id) {
        return StudentResponse.from(findStudentEntity(id));
    }

    @Transactional
    public void deleteStudent(Long id) {
        StudentEntity student = findStudentEntity(id);
        if (enrollmentRepository.existsByStudentId(id)) {
            throw new ValidationException(student.getFirstName() + " " + student.getLastName()
                    + " cannot be removed (enrolled in section).");
        }
        studentRepository.delete(student);
    }

    public StudentEntity findStudentEntity(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found: " + id));
    }

    private void validateTypeSpecificFields(CreateStudentRequest request) {
        switch (request.getStudentType()) {
            case RESIDENT -> {
                if (request.getScholarship() != null && request.getScholarship() > 10000) {
                    throw new ValidationException("INVALID: scholarship amount cannot be greater than $10,000.");
                }
            }
            case NON_RESIDENT -> {
                if (request.getTriState() != null || request.getStudyAbroad() != null) {
                    throw new ValidationException("Non-resident students cannot include triState or studyAbroad.");
                }
            }
            case TRI_STATE -> {
                String state = request.getTriState();
                if (state == null || (!"NY".equals(state) && !"CT".equals(state))) {
                    throw new ValidationException((state == null ? "null" : state) + ": Invalid state code.");
                }
            }
            case INTERNATIONAL -> {
                if (request.getStudyAbroad() == null) {
                    throw new ValidationException("studyAbroad is required for international students.");
                }
            }
        }
    }
}
