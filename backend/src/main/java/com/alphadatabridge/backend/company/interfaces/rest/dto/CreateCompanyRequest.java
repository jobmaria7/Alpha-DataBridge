package com.alphadatabridge.backend.company.interfaces.rest.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateCompanyRequest(

        @NotBlank
        @Size(max = 255)
        String legalName,

        @Size(max = 255)
        String tradeName,

        @NotBlank
        @Size(max = 50)
        String taxNumber,

        @Email
        @Size(max = 255)
        String email,

        @Size(max = 50)
        String phone
) {
}
