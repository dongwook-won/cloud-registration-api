package com.dongwook.registration.service;

import com.dongwook.registration.domain.SectionPeriods;
import com.dongwook.registration.dto.CreateSectionRequest;
import com.dongwook.registration.dto.SectionResponse;
import com.dongwook.registration.entity.SectionEntity;
import com.dongwook.registration.exception.ResourceNotFoundException;
import com.dongwook.registration.exception.ValidationException;
import com.dongwook.registration.repository.EnrollmentRepository;
import com.dongwook.registration.repository.SectionRepository;
import java.util.Comparator;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class SectionService {

    private final SectionRepository sectionRepository;
    private final EnrollmentRepository enrollmentRepository;

    @Transactional
    public SectionResponse createSection(CreateSectionRequest request) {
        SectionPeriods.validatePeriod(request.getPeriod());

        if (sectionRepository.existsByCourseCodeAndPeriod(request.getCourse(), request.getPeriod())) {
            throw new ValidationException("INVALID: " + request.getCourse() + " period "
                    + request.getPeriod() + " already exists.");
        }
        if (sectionRepository.existsByInstructorAndPeriod(request.getInstructor(), request.getPeriod())) {
            throw new ValidationException("INVALID: " + request.getInstructor() + " time conflict.");
        }
        if (sectionRepository.existsByClassroomAndPeriod(request.getClassroom(), request.getPeriod())) {
            throw new ValidationException("INVALID: " + request.getClassroom() + " not available.");
        }

        SectionEntity entity = new SectionEntity();
        entity.setCourseCode(request.getCourse());
        entity.setPeriod(request.getPeriod());
        entity.setInstructor(request.getInstructor());
        entity.setClassroom(request.getClassroom());

        SectionEntity saved = sectionRepository.save(entity);
        return SectionResponse.from(saved, 0);
    }

    @Transactional(readOnly = true)
    public List<SectionResponse> listSections() {
        return sectionRepository.findAll().stream()
                .sorted(Comparator
                        .comparing(SectionEntity::getCourseCode)
                        .thenComparingInt(SectionEntity::getPeriod))
                .map(section -> SectionResponse.from(section, enrollmentRepository.countBySection_Id(section.getId())))
                .toList();
    }

    @Transactional(readOnly = true)
    public SectionResponse getSection(Long id) {
        SectionEntity section = findSectionEntity(id);
        return SectionResponse.from(section, enrollmentRepository.countBySection_Id(section.getId()));
    }

    @Transactional
    public void deleteSection(Long id) {
        SectionEntity section = findSectionEntity(id);
        long enrolled = enrollmentRepository.countBySection_Id(id);
        if (enrolled > 0) {
            throw new ValidationException(section.getCourseCode() + " "
                    + SectionPeriods.timeString(section.getPeriod())
                    + " cannot be removed [" + enrolled + " student(s) enrolled]");
        }
        sectionRepository.delete(section);
    }

    public SectionEntity findSectionEntity(Long id) {
        return sectionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Section not found: " + id));
    }
}
