package com.dongwook.registration.controller;

import com.dongwook.registration.dto.EnrollRequest;
import com.dongwook.registration.dto.EnrollmentResponse;
import com.dongwook.registration.service.EnrollmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sections/{sectionId}/enrollments")
@RequiredArgsConstructor
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EnrollmentResponse enroll(@PathVariable Long sectionId,
                                     @Valid @RequestBody EnrollRequest request) {
        return enrollmentService.enroll(sectionId, request);
    }

    @DeleteMapping("/{studentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void drop(@PathVariable Long sectionId, @PathVariable Long studentId) {
        enrollmentService.drop(sectionId, studentId);
    }
}
