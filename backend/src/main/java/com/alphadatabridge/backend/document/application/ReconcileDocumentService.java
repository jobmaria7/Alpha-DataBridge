package com.alphadatabridge.backend.document.application;

import com.alphadatabridge.backend.document.domain.Document;
import com.alphadatabridge.backend.document.domain.reconciliation.DocumentReconciler;
import com.alphadatabridge.backend.document.domain.reconciliation.ReconciliationResult;
import com.alphadatabridge.backend.document.infrastructure.DocumentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class ReconcileDocumentService {

    private final DocumentRepository documentRepository;
    private final DocumentReconciler documentReconciler;

    public ReconcileDocumentService(
            DocumentRepository documentRepository,
            DocumentReconciler documentReconciler
    ) {
        this.documentRepository = documentRepository;
        this.documentReconciler = documentReconciler;
    }

    @Transactional(readOnly = true)
    public ReconciliationResult execute(
            UUID expectedId,
            UUID actualId
    ) {

        if (expectedId.equals(actualId)) {
            throw new IllegalArgumentException(
                    "Expected and actual documents must be different"
            );
        }

        Document expected = documentRepository.findById(expectedId)
                .orElseThrow(() ->
                        new DocumentNotFoundException(expectedId)
                );

        Document actual = documentRepository.findById(actualId)
                .orElseThrow(() ->
                        new DocumentNotFoundException(actualId)
                );

        return documentReconciler.reconcile(
                expected,
                actual
        );
    }
}
