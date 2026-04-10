package com.example.demo.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Report;
import com.example.demo.repository.ReportRepository;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin(origins="http://localhost:5173")
public class ReportController {

    @Autowired
    private ReportRepository reportRepo;

    @PostMapping
    public Report createReport(@RequestBody Report report) {

        report.setStatus("Pending");
        return reportRepo.save(report);
    }

    @GetMapping
    public List<Report> getAllReports(@RequestParam(required = false) Integer userId) {

        if (userId != null) {
            return reportRepo.findByUserIdOrderByIdDesc(userId);
        }
        return reportRepo.findAll();
    }
}
