package com.alphadatabridge.backend.document.application;

import com.alphadatabridge.backend.document.domain.Document;
import com.alphadatabridge.backend.document.infrastructure.DocumentRepository;
import com.alphadatabridge.backend.document.infrastructure.DocumentSpecifications;
import com.alphadatabridge.backend.document.interfaces.rest.dto.DocumentFilterRequest;
import com.alphadatabridge.backend.document.interfaces.rest.dto.DocumentPageResponse;
import com.alphadatabridge.backend.document.interfaces.rest.dto.DocumentResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ListDocumentsService {

    private final DocumentRepository documentRepository;

    public ListDocumentsService(DocumentRepository documentRepository) {
        this.documentRepository = documentRepository;
    }

    @Transactional(readOnly = true)
    public DocumentPageResponse execute(
            DocumentFilterRequest filter,
            Pageable pageable) {

        Specification<Document> specification = Specification
                .where(DocumentSpecifications.companyIdEquals(filter.companyId()))
                .and(DocumentSpecifications.customerIdEquals(filter.customerId()))
                .and(DocumentSpecifications.documentTypeEquals(filter.documentType()))
                .and(DocumentSpecifications.statusEquals(filter.status()))
                .and(DocumentSpecifications.documentNumberContains(filter.documentNumber()))
                .and(DocumentSpecifications.seriesContains(filter.series()));

        Page<DocumentResponse> page = documentRepository
                .findAll(specification, pageable)
                .map(DocumentResponse::from);

        return DocumentPageResponse.from(page);
    }
}