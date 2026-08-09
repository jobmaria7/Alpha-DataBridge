package com.alphadatabridge.backend.document.interfaces.rest.dto;

import com.alphadatabridge.backend.document.domain.reconciliation.ReconciliationDifference;

public record ReconciliationDifferenceResponse(
        String field,
        String expected,
        String actual,
        String message
) {

    public static ReconciliationDifferenceResponse from(
            ReconciliationDifference difference
    ) {
        return new ReconciliationDifferenceResponse(
                difference.field(),
                difference.expected(),
                difference.actual(),
                difference.message()
        );
    }
}
