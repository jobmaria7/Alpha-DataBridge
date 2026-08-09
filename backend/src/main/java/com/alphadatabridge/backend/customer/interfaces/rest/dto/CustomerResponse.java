package com.alphadatabridge.backend.customer.interfaces.rest.dto;

import com.alphadatabridge.backend.customer.domain.Customer;

import java.time.OffsetDateTime;
import java.util.UUID;

public record CustomerResponse(
        UUID id,
        UUID companyId,
        String taxNumber,
        String name,
        String email,
        String phone,
        boolean active,
        OffsetDateTime createdAt
) {

    public static CustomerResponse from(Customer customer) {
        return new CustomerResponse(
                customer.getId(),
                customer.getCompanyId(),
                customer.getTaxNumber(),
                customer.getName(),
                customer.getEmail(),
                customer.getPhone(),
                customer.isActive(),
                customer.getCreatedAt()
        );
    }
}