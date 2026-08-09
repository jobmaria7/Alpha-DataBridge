package com.alphadatabridge.backend.document.interfaces.rest.dto;

import com.alphadatabridge.backend.document.domain.DocumentSource;
import com.alphadatabridge.backend.document.domain.DocumentType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public record CreateDocumentRequest(

        @NotNull
        UUID companyId,

        @NotNull
        UUID customerId,

        String externalId,

        @NotBlank
        String documentNumber,

        String series,

        @NotNull
        DocumentType documentType,

        @NotNull
        LocalDate documentDate,

        @NotNull
        DocumentSource source,

        @NotBlank
        String currency,

        @NotEmpty
        List<@Valid DocumentLineRequest> lines
) {
}