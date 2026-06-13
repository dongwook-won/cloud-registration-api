package com.dongwook.registration.service;

import com.dongwook.registration.domain.CourseCode;
import com.dongwook.registration.domain.SectionPeriods;
import com.dongwook.registration.domain.Standing;
import com.dongwook.registration.domain.StudentType;
import com.dongwook.registration.dto.EnrollRequest;
import com.dongwook.registration.dto.EnrollmentResponse;
import com.dongwook.registration.entity.EnrollmentEntity;
import com.dongwook.registration.entity.SectionEntity;
import com.dongwook.registration.entity.StudentEntity;
import com.dongwook.registration.exception.ResourceNotFoundException;
import com.dongwook.registration.exception.ValidationException;
import com.dongwook.registration.repository.EnrollmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class EnrollmentService {

    private static final int MAX_CREDITS = 20;
    private static final int STUDY_ABROAD_MAX_CREDITS = 12;

    private final EnrollmentRepository enrollmentRepository;
    private final StudentService studentService;
    private final SectionService sectionService;

    @Transactional
    public EnrollmentResponse enroll(Long sectionId, EnrollRequest request) {
        StudentEntity student = studentService.findStudentEntity(request.getStudentId());
        SectionEntity section = sectionService.findSectionEntity(sectionId);
        CourseCode course = section.getCourseCode();

        if (enrollmentRepository.existsBySectionIdAndStudentId(sectionId, student.getId())) {
            throw new ValidationException("[" + student.getFirstName() + " " + student.getLastName()
                    + " " + student.getDateOfBirth() + "] already enrolled in " + course);
        }
        if (enrollmentRepository.existsByStudentIdAndCourseCode(student.getId(), course)) {
            throw new ValidationException("[" + student.getFirstName() + " " + student.getLastName()
                    + " " + student.getDateOfBirth() + "] already enrolled in " + course);
        }

        Standing standing = Standing.fromCreditsCompleted(student.getCreditsCompleted());
        if (!standing.meetsMinimum(course.getMinStanding())) {
            throw new ValidationException("Prereq: " + course.getMinStanding() + " - ["
                    + student.getFirstName() + " " + student.getLastName() + " " + student.getDateOfBirth()
                    + "] [" + standing + "]");
        }
        if (course.getMajorOnly() != null && student.getMajor() != course.getMajorOnly()) {
            throw new ValidationException("Prereq: major only - ["
                    + student.getFirstName() + " " + student.getLastName() + " " + student.getDateOfBirth()
                    + "] [" + student.getMajor() + "]");
        }
        if (enrollmentRepository.existsByStudentIdAndSectionPeriod(student.getId(), section.getPeriod())) {
            throw new ValidationException("Time conflict: [" + student.getFirstName() + " " + student.getLastName()
                    + " " + student.getDateOfBirth() + "] enrolled in another class at period "
                    + section.getPeriod());
        }

        int currentCredits = enrollmentRepository.findByStudentWithSection(student).stream()
                .mapToInt(enrollment -> enrollment.getSection().getCourseCode().getCredits())
                .sum();
        int newTotal = currentCredits + course.getCredits();
        if (newTotal > MAX_CREDITS) {
            throw new ValidationException("Cannot enroll [" + student.getFirstName() + " " + student.getLastName()
                    + " " + student.getDateOfBirth() + "]; now has " + currentCredits
                    + " will exceeds credit limit of 20.");
        }
        if (student.getStudentType() == StudentType.INTERNATIONAL
                && Boolean.TRUE.equals(student.getStudyAbroad())
                && newTotal > STUDY_ABROAD_MAX_CREDITS) {
            throw new ValidationException("International student study abroad cannot enroll more than 12 credits.");
        }
        if (enrollmentRepository.countBySection_Id(sectionId) >= SectionEntity.CAPACITY) {
            throw new ValidationException("Cannot enroll [" + student.getFirstName() + " " + student.getLastName()
                    + " " + student.getDateOfBirth() + "], " + course + " "
                    + SectionPeriods.timeString(section.getPeriod()) + " is full.");
        }

        EnrollmentEntity enrollment = enrollmentRepository.save(new EnrollmentEntity(student, section));
        return EnrollmentResponse.builder()
                .enrollmentId(enrollment.getId())
                .studentId(student.getId())
                .sectionId(section.getId())
                .message("Enrolled in " + course + " " + SectionPeriods.timeString(section.getPeriod()))
                .build();
    }

    @Transactional
    public void drop(Long sectionId, Long studentId) {
        EnrollmentEntity enrollment = enrollmentRepository.findBySectionIdAndStudentId(sectionId, studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment not found for student "
                        + studentId + " in section " + sectionId));
        enrollmentRepository.delete(enrollment);
    }
}
