package com.dongwook.registration.repository;

import com.dongwook.registration.domain.CourseCode;
import com.dongwook.registration.entity.EnrollmentEntity;
import com.dongwook.registration.entity.StudentEntity;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface EnrollmentRepository extends JpaRepository<EnrollmentEntity, Long> {

    @Query("""
            SELECT CASE WHEN COUNT(e) > 0 THEN true ELSE false END
            FROM EnrollmentEntity e
            WHERE e.student.id = :studentId
              AND e.section.period = :period
            """)
    boolean existsByStudentIdAndSectionPeriod(@Param("studentId") Long studentId,
                                              @Param("period") int period);

    boolean existsByStudentId(Long studentId);

    long countBySection_Id(Long sectionId);

    List<EnrollmentEntity> findByStudentId(Long studentId);

    Optional<EnrollmentEntity> findBySectionIdAndStudentId(Long sectionId, Long studentId);

    boolean existsBySectionIdAndStudentId(Long sectionId, Long studentId);

    @Query("""
            SELECT CASE WHEN COUNT(e) > 0 THEN true ELSE false END
            FROM EnrollmentEntity e
            WHERE e.student.id = :studentId
              AND e.section.courseCode = :courseCode
            """)
    boolean existsByStudentIdAndCourseCode(@Param("studentId") Long studentId,
                                           @Param("courseCode") CourseCode courseCode);

    @Query("""
            SELECT e
            FROM EnrollmentEntity e
            JOIN FETCH e.section s
            WHERE e.student = :student
            """)
    List<EnrollmentEntity> findByStudentWithSection(@Param("student") StudentEntity student);
}
