package com.alphadatabridge.backend.company.infrastructure;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alphadatabridge.backend.company.domain.Company;

public interface CompanyRepository extends JpaRepository<Company, UUID> {

    boolean existsByTaxNumber(String taxNumber);
}
