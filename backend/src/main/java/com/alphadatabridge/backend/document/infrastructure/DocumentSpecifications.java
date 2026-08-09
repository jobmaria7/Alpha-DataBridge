package com.alphadatabridge.backend.document.infrastructure;

import com.alphadatabridge.backend.document.domain.Document;
import com.alphadatabridge.backend.document.domain.DocumentStatus;
import com.alphadatabridge.backend.document.domain.DocumentType;
import org.springframework.data.jpa.domain.Specification;

import java.util.UUID;

public final class DocumentSpecifications {

    private DocumentSpecifications() {
    }

    public static Specification<Document> companyIdEquals(UUID companyId) {
        return (root, query, criteriaBuilder) ->
                companyId == null
                        ? null
                        : criteriaBuilder.equal(root.get("companyId"), companyId);
    }

    public static Specification<Document> customerIdEquals(UUID customerId) {
        return (root, query, criteriaBuilder) ->
                customerId == null
                        ? null
                        : criteriaBuilder.equal(root.get("customerId"), customerId);
    }

    public static Specification<Document> documentTypeEquals(DocumentType documentType) {
        return (root, query, criteriaBuilder) ->
                documentType == null
                        ? null
                        : criteriaBuilder.equal(root.get("documentType"), documentType);
    }

    public static Specification<Document> statusEquals(DocumentStatus status) {
        return (root, query, criteriaBuilder) ->
                status == null
                        ? null
                        : criteriaBuilder.equal(root.get("status"), status);
    }

    public static Specification<Document> documentNumberContains(String documentNumber) {
        return (root, query, criteriaBuilder) ->
                documentNumber == null || documentNumber.isBlank()
                        ? null
                        : criteriaBuilder.like(
                                criteriaBuilder.lower(root.get("documentNumber")),
                                "%" + documentNumber.toLowerCase() + "%"
                        );
    }

    public static Specification<Document> seriesContains(String series) {
        return (root, query, criteriaBuilder) ->
                series == null || series.isBlank()
                        ? null
                        : criteriaBuilder.like(
                                criteriaBuilder.lower(root.get("series")),
                                "%" + series.toLowerCase() + "%"
                        );
    }
}