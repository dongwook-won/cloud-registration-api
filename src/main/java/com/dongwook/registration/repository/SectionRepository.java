package com.dongwook.registration.repository;

import com.dongwook.registration.domain.CourseCode;
import com.dongwook.registration.domain.Instructor;
import com.dongwook.registration.domain.Classroom;
import com.dongwook.registration.entity.SectionEntity;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SectionRepository extends JpaRepository<SectionEntity, Long> {

    Optional<SectionEntity> findByCourseCodeAndPeriod(CourseCode courseCode, int period);

    boolean existsByCourseCodeAndPeriod(CourseCode courseCode, int period);

    boolean existsByInstructorAndPeriod(Instructor instructor, int period);

    boolean existsByClassroomAndPeriod(Classroom classroom, int period);

    List<SectionEntity> findByPeriod(int period);
}
