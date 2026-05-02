package com.example.interview.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.interview.model.Candidate;

public interface CandidateRepository extends JpaRepository<Candidate, Integer> {
}