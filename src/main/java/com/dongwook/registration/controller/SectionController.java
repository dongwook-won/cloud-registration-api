package com.dongwook.registration.controller;

import com.dongwook.registration.dto.CreateSectionRequest;
import com.dongwook.registration.dto.SectionResponse;
import com.dongwook.registration.service.SectionService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sections")
@RequiredArgsConstructor
public class SectionController {

    private final SectionService sectionService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SectionResponse createSection(@Valid @RequestBody CreateSectionRequest request) {
        return sectionService.createSection(request);
    }

    @GetMapping
    public List<SectionResponse> listSections() {
        return sectionService.listSections();
    }

    @GetMapping("/{id}")
    public SectionResponse getSection(@PathVariable Long id) {
        return sectionService.getSection(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSection(@PathVariable Long id) {
        sectionService.deleteSection(id);
    }
}
