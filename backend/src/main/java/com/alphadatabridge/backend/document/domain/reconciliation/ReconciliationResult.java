package com.alphadatabridge.backend.document.domain.reconciliation;

import java.util.List;

public record ReconciliationResult(
        ReconciliationStatus status,
        List<ReconciliationDifference> differences
) {

    public static ReconciliationResult matched() {
        return new ReconciliationResult(
                ReconciliationStatus.MATCHED,
                List.of()
        );
    }

    public static ReconciliationResult mismatched(
            List<ReconciliationDifference> differences
    ) {
        return new ReconciliationResult(
                ReconciliationStatus.MISMATCHED,
                List.copyOf(differences)
        );
    }
}
