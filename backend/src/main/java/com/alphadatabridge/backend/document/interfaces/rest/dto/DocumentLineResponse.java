package com.alphadatabridge.backend.document.interfaces.rest.dto;

import com.alphadatabridge.backend.document.domain.DocumentLine;

import java.math.BigDecimal;
import java.util.UUID;

public record DocumentLineResponse(
        UUID id,
        Integer lineNumber,
        String productCode,
        String description,
        BigDecimal quantity,
        BigDecimal unitPrice,
        BigDecimal discountAmount,
        BigDecimal taxRate,
        BigDecimal taxAmount,
        BigDecimal totalAmount
) {

    public static DocumentLineResponse from(DocumentLine line) {
        return new DocumentLineResponse(
                line.getId(),
                line.getLineNumber(),
                line.getProductCode(),
                line.getDescription(),
                line.getQuantity(),
                line.getUnitPrice(),
                line.getDiscountAmount(),
                line.getTaxRate(),
                line.getTaxAmount(),
                line.getTotalAmount()
        );
    }
}