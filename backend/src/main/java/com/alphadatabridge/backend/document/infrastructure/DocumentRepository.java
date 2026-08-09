package com.alphadatabridge.backend.document.infrastructure;

import com.alphadatabridge.backend.document.domain.Document;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.UUID;

public interface DocumentRepository
        extends JpaRepository<Document, UUID>,
        JpaSpecificationExecutor<Document> {

    boolean existsByCompanyIdAndSeriesAndDocumentNumber(
            UUID companyId,
            String series,
            String documentNumber);
}