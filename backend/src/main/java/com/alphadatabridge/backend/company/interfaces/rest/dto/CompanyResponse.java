package com.alphadatabridge.backend.company.interfaces.rest.dto;

import java.time.OffsetDateTime;
import java.util.UUID;

import com.alphadatabridge.backend.company.domain.Company;

public record CompanyResponse(
        UUID id,
        String legalName,
        String tradeName,
        String taxNumber,
        String email,
        String phone,
        boolean active,
        OffsetDateTime createdAt
) {

    public static CompanyResponse from(Company company) {
        return new CompanyResponse(
                company.getId(),
                company.getLegalName(),
                company.getTradeName(),
                company.getTaxNumber(),
                company.getEmail(),
                company.getPhone(),
                company.isActive(),
                company.getCreatedAt()
        );
    }
}
