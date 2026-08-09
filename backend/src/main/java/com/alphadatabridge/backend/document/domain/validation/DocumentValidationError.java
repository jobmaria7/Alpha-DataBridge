package com.alphadatabridge.backend.document.domain.validation;

public record DocumentValidationError(
        String code,
        String field,
        String message
) {
}
