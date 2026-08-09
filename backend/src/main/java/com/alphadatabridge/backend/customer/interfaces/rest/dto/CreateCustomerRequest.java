package com.alphadatabridge.backend.customer.interfaces.rest.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record CreateCustomerRequest(

        @NotNull
        UUID companyId,

        @NotBlank
        String taxNumber,

        @NotBlank
        String name,

        @Email
        String email,

        String phone
) {
}