package com.example.Day1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Day1.Model.InternApplicants;

public interface InternApplicantsRepository extends JpaRepository<InternApplicants, Integer> {
}