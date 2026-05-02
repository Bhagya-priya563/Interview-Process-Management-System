package com.example.interview.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.interview.model.Candidate;
import com.example.interview.repository.CandidateRepository;

@Service
public class CandidateService {

    @Autowired
    private CandidateRepository repo;

    public List<Candidate> getAll() {
        return repo.findAll();
    }

    public void save(Candidate c) {     // ✅ THIS METHOD MUST EXIST
        repo.save(c);
    }

    public void delete(int id) {        // ✅ THIS METHOD MUST EXIST
        repo.deleteById(id);
    }

    public Candidate getById(int id) {
        return repo.findById(id).orElse(null);
    }
}