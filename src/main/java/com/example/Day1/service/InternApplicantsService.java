package com.example.Day1.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Day1.Model.InternApplicants;
import com.example.Day1.repository.InternApplicantsRepository;

@Service
public class InternApplicantsService {

    @Autowired
    private InternApplicantsRepository repo;

    public List<InternApplicants> getAllApplicants() {
        return repo.findAll();
    }
}