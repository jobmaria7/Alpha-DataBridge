package com.alphadatabridge.backend.document.domain.reconciliation;

public record ReconciliationDifference(
        String field,
        String expected,
        String actual,
        String message
) {
}