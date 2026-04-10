package com.example.demo.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.SupportRequest;
import com.example.demo.repository.SupportRepository;

@RestController
@RequestMapping("/api/support")
@CrossOrigin(origins="http://localhost:5173")
public class SupportController {

    @Autowired
    private SupportRepository supportRepo;

    @PostMapping
    public SupportRequest createSupport(
            @RequestBody SupportRequest request) {

        request.setStatus("Open");
        return supportRepo.save(request);
    }

    @GetMapping
    public List<SupportRequest> getAll() {

        return supportRepo.findAll();
    }
}