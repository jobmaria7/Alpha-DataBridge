package com.alphadatabridge.backend.document.interfaces.rest.dto;

import com.alphadatabridge.backend.document.domain.DocumentStatus;
import com.alphadatabridge.backend.document.domain.DocumentType;

import java.util.UUID;

public record DocumentFilterRequest(
        UUID companyId,
        UUID customerId,
        DocumentType documentType,
        DocumentStatus status,
        String documentNumber,
        String series
) {
}