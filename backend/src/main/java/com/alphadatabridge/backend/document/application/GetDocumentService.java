package com.alphadatabridge.backend.document.application;

import com.alphadatabridge.backend.document.domain.Document;
import com.alphadatabridge.backend.document.infrastructure.DocumentRepository;
import com.alphadatabridge.backend.document.interfaces.rest.dto.DocumentResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class GetDocumentService {

    private final DocumentRepository documentRepository;

    public GetDocumentService(DocumentRepository documentRepository) {
        this.documentRepository = documentRepository;
    }

    @Transactional(readOnly = true)
    public DocumentResponse execute(UUID id) {

        Document document = documentRepository.findById(id)
                .orElseThrow(() ->
                        new DocumentNotFoundException(id)
                );

        return DocumentResponse.from(document);
    }
}