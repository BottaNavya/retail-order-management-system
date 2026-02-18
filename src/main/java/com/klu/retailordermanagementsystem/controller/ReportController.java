package com.klu.retailordermanagementsystem.controller;

import com.klu.retailordermanagementsystem.dto.SalesReportDto;
import com.klu.retailordermanagementsystem.service.ReportService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/sales")
    public SalesReportDto getSalesReport(
            @RequestParam String from,
            @RequestParam String to) {

        return reportService.getSalesReport(from, to);
    }
}
