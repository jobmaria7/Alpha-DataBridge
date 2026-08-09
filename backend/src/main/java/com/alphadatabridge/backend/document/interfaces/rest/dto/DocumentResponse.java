package com.alphadatabridge.backend.document.interfaces.rest.dto;

import com.alphadatabridge.backend.document.domain.Document;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

public record DocumentResponse(
        UUID id,
        UUID companyId,
        UUID customerId,
        String documentNumber,
        String series,
        String documentType,
        LocalDate documentDate,
        BigDecimal subtotal,
        BigDecimal discountAmount,
        BigDecimal taxAmount,
        BigDecimal totalAmount,
        String currency,
        String source,
        String status,
        OffsetDateTime createdAt,
        List<DocumentLineResponse> lines
) {

    public static DocumentResponse from(Document document) {

        return new DocumentResponse(
                document.getId(),
                document.getCompanyId(),
                document.getCustomerId(),
                document.getDocumentNumber(),
                document.getSeries(),
                document.getDocumentType().name(),
                document.getDocumentDate(),
                document.getSubtotal(),
                document.getDiscountAmount(),
                document.getTaxAmount(),
                document.getTotalAmount(),
                document.getCurrency(),
                document.getSource().name(),
                document.getStatus().name(),
                document.getCreatedAt(),
                document.getLines().stream()
                        .map(DocumentLineResponse::from)
                        .toList()
        );
    }
}