package com.alphadatabridge.backend.document.interfaces.rest.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record DocumentLineRequest(

        @NotNull
        @Positive
        Integer lineNumber,

        String productCode,

        @NotBlank
        String description,

        @NotNull
        @Positive
        BigDecimal quantity,

        @NotNull
        @PositiveOrZero
        BigDecimal unitPrice,

        @NotNull
        @PositiveOrZero
        BigDecimal discountAmount,

        @NotNull
        @DecimalMin("0.00")
        @DecimalMax("100.00")
        BigDecimal taxRate
) {
}