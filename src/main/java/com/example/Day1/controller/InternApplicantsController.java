package com.example.Day1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.Day1.Model.InternApplicants;
import com.example.Day1.service.InternApplicantsService;

@RestController
@RequestMapping("/api")
public class InternApplicantsController {

    @Autowired
    private InternApplicantsService service;

    @GetMapping("/applicants")
    public List<InternApplicants> getAllApplicants() {
        return service.getAllApplicants();
    }
}