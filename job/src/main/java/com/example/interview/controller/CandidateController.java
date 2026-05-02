package com.example.interview.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.interview.model.Candidate;
import com.example.interview.service.CandidateService;

@Controller
public class CandidateController {

    @Autowired
    private CandidateService service;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("candidates", service.getAll());
        return "index";
    }

    @GetMapping("/test")
    @ResponseBody
    public String test() {
        return "WORKING";
    }

    @PostMapping("/add")
    public String add(Candidate c) {
        service.save(c);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        service.delete(id);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable int id, Model model) {
        model.addAttribute("candidate", service.getById(id));
        return "edit";
    }

    @PostMapping("/update")
    public String update(Candidate c) {
        service.save(c);
        return "redirect:/";
    }
}