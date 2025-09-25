package com.primedrive.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.primedrive.bean.Company;

public interface CompanyRepository extends JpaRepository<Company, Long> {
}
