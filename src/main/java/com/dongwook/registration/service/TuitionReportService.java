package com.dongwook.registration.service;

import com.dongwook.registration.domain.TuitionCalculator;
import com.dongwook.registration.dto.TuitionReportLine;
import com.dongwook.registration.entity.EnrollmentEntity;
import com.dongwook.registration.entity.StudentEntity;
import com.dongwook.registration.repository.EnrollmentRepository;
import com.dongwook.registration.repository.StudentRepository;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class TuitionReportService {

    private final StudentRepository studentRepository;
    private final EnrollmentRepository enrollmentRepository;

    @Transactional(readOnly = true)
    public List<TuitionReportLine> tuitionReport() {
        List<TuitionReportLine> lines = new ArrayList<>();
        List<StudentEntity> students = studentRepository.findAll().stream()
                .sorted(Comparator
                        .comparing(StudentEntity::getLastName, String.CASE_INSENSITIVE_ORDER)
                        .thenComparing(StudentEntity::getFirstName, String.CASE_INSENSITIVE_ORDER)
                        .thenComparing(StudentEntity::getDateOfBirth))
                .toList();

        for (StudentEntity student : students) {
            List<EnrollmentEntity> enrollments = enrollmentRepository.findByStudentWithSection(student);
            int creditsEnrolled = enrollments.stream()
                    .mapToInt(enrollment -> enrollment.getSection().getCourseCode().getCredits())
                    .sum();
            if (creditsEnrolled == 0) {
                continue;
            }
            double tuition = TuitionCalculator.calculate(student, creditsEnrolled);
            lines.add(TuitionReportLine.builder()
                    .studentId(student.getId())
                    .studentName(student.getFirstName() + " " + student.getLastName())
                    .studentType(student.getStudentType().name())
                    .creditsEnrolled(creditsEnrolled)
                    .tuitionDue(tuition)
                    .build());
        }
        return lines;
    }
}
