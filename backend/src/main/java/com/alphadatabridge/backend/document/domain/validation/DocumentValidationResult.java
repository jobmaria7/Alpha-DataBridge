package com.alphadatabridge.backend.document.domain.validation;

import java.util.List;

public record DocumentValidationResult(
        boolean valid,
        List<DocumentValidationError> errors
) {

    public static DocumentValidationResult success() {
        return new DocumentValidationResult(
                true,
                List.of()
        );
    }

    public static DocumentValidationResult invalid(
            List<DocumentValidationError> errors
    ) {
        return new DocumentValidationResult(
                false,
                List.copyOf(errors)
        );
    }
}
