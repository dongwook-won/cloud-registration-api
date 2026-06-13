package com.dongwook.registration.controller;

import com.dongwook.registration.dto.TuitionReportLine;
import com.dongwook.registration.service.TuitionReportService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {

    private final TuitionReportService tuitionReportService;

    @GetMapping("/tuition")
    public List<TuitionReportLine> tuitionReport() {
        return tuitionReportService.tuitionReport();
    }
}
