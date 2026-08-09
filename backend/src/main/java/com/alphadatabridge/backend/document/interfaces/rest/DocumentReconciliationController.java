package com.alphadatabridge.backend.document.interfaces.rest;

import com.alphadatabridge.backend.document.application.ReconcileDocumentService;
import com.alphadatabridge.backend.document.domain.reconciliation.ReconciliationResult;
import com.alphadatabridge.backend.document.interfaces.rest.dto.ReconciliationResponse;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/documents")
public class DocumentReconciliationController {

    private final ReconcileDocumentService reconcileDocumentService;

    public DocumentReconciliationController(
            ReconcileDocumentService reconcileDocumentService
    ) {
        this.reconcileDocumentService = reconcileDocumentService;
    }

    @PostMapping("/{expectedId}/reconcile/{actualId}")
    public ReconciliationResponse reconcile(
            @PathVariable UUID expectedId,
            @PathVariable UUID actualId
    ) {

        ReconciliationResult result =
                reconcileDocumentService.execute(
                        expectedId,
                        actualId
                );

        return ReconciliationResponse.from(result);
    }
}
