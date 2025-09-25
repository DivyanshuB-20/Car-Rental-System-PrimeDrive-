package com.primedrive.controller;

import com.primedrive.bean.Company;
import com.primedrive.bean.Variant;
import com.primedrive.repo.CompanyRepository;
import com.primedrive.repo.VariantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/variants")
@CrossOrigin(origins = "*")
public class VariantController {

    @Autowired
    private VariantRepository variantRepository;

    @Autowired
    private CompanyRepository companyRepository;

    @PostMapping("/add")
    public Variant addVariant(@RequestBody Variant variant) {
   System.out.println(variant);

        return variantRepository.save(variant);
    }
    
    @GetMapping("/allVarients")
    public List<Variant> getAllVarients() {
        return variantRepository.findAll();
    }
    
}

