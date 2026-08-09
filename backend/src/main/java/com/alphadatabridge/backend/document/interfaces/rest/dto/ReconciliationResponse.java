package com.alphadatabridge.backend.document.interfaces.rest.dto;

import com.alphadatabridge.backend.document.domain.reconciliation.ReconciliationResult;

import java.util.List;

public record ReconciliationResponse(
        String status,
        List<ReconciliationDifferenceResponse> differences
) {

    public static ReconciliationResponse from(
            ReconciliationResult result
    ) {
        return new ReconciliationResponse(
                result.status().name(),
                result.differences()
                        .stream()
                        .map(ReconciliationDifferenceResponse::from)
                        .toList()
        );
    }
}
