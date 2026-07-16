package com.smartlearning.backend.service;

import com.smartlearning.backend.entity.Company;

import java.util.List;
import java.util.Optional;

public interface CompanyService {

    Company saveCompany(Company company);

    List<Company> getAllCompanies();

    Optional<Company> getCompanyById(Long id);

    Company updateCompany(Long id, Company company);

    void deleteCompany(Long id);
}