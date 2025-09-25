package com.primedrive.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.primedrive.bean.Company;
import com.primedrive.repo.CompanyRepository;

@CrossOrigin(origins = "http://localhost:3000") // Allow React frontend
@RestController
@RequestMapping("/api/company")
public class CompanyController {

    @Autowired
    private CompanyRepository companyRepository;

    @PostMapping
    public Company addCompany(@RequestBody Company company) {
        return companyRepository.save(company);
    }

    @GetMapping
    public java.util.List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }
}
