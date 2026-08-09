package com.alphadatabridge.backend.company.application;

import com.alphadatabridge.backend.company.domain.Company;
import com.alphadatabridge.backend.company.infrastructure.CompanyRepository;
import com.alphadatabridge.backend.company.interfaces.rest.dto.CreateCompanyRequest;
import com.alphadatabridge.backend.company.interfaces.rest.dto.CompanyResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class CreateCompanyService {

    private final CompanyRepository companyRepository;

    public CreateCompanyService(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    @Transactional
    public CompanyResponse execute(CreateCompanyRequest request) {

        if (companyRepository.existsByTaxNumber(request.taxNumber())) {
            throw new IllegalArgumentException(
                    "A company with tax number " + request.taxNumber() + " already exists"
            );
        }

        Company company = new Company(
                UUID.randomUUID(),
                request.legalName(),
                request.tradeName(),
                request.taxNumber(),
                request.email(),
                request.phone()
        );

        Company savedCompany = companyRepository.save(company);

        return CompanyResponse.from(savedCompany);
    }
}