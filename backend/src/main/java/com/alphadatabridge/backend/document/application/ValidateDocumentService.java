package com.alphadatabridge.backend.document.application;

import com.alphadatabridge.backend.document.domain.Document;
import com.alphadatabridge.backend.document.domain.validation.DocumentValidationResult;
import com.alphadatabridge.backend.document.domain.validation.DocumentValidator;
import com.alphadatabridge.backend.document.infrastructure.DocumentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class ValidateDocumentService {

    private final DocumentRepository documentRepository;
    private final DocumentValidator documentValidator;

    public ValidateDocumentService(
            DocumentRepository documentRepository,
            DocumentValidator documentValidator
    ) {
        this.documentRepository = documentRepository;
        this.documentValidator = documentValidator;
    }

    @Transactional
    public DocumentValidationResult execute(UUID id) {

        Document document = documentRepository.findById(id)
                .orElseThrow(() ->
                        new DocumentNotFoundException(id)
                );

        DocumentValidationResult result =
                documentValidator.validate(document);

        if (result.valid()) {
            document.markAsValidated();
        } else {
            document.markAsRejected();
        }

        documentRepository.save(document);

        return result;
    }
}
