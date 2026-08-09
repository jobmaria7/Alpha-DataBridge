package com.alphadatabridge.backend.document.application;

import com.alphadatabridge.backend.company.infrastructure.CompanyRepository;
import com.alphadatabridge.backend.customer.domain.Customer;
import com.alphadatabridge.backend.customer.infrastructure.CustomerRepository;
import com.alphadatabridge.backend.document.domain.Document;
import com.alphadatabridge.backend.document.domain.DocumentLine;
import com.alphadatabridge.backend.document.infrastructure.DocumentRepository;
import com.alphadatabridge.backend.document.interfaces.rest.dto.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class CreateDocumentService {

    private final DocumentRepository documentRepository;
    private final CompanyRepository companyRepository;
    private final CustomerRepository customerRepository;

    public CreateDocumentService(
            DocumentRepository documentRepository,
            CompanyRepository companyRepository,
            CustomerRepository customerRepository
    ) {
        this.documentRepository = documentRepository;
        this.companyRepository = companyRepository;
        this.customerRepository = customerRepository;
    }

    @Transactional
    public DocumentResponse execute(CreateDocumentRequest request) {

        companyRepository.findById(request.companyId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Company not found")
                );

        Customer customer = customerRepository.findById(request.customerId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Customer not found")
                );

        if (!customer.getCompanyId().equals(request.companyId())) {
            throw new IllegalArgumentException(
                    "Customer does not belong to company"
            );
        }

        if (documentRepository
                .existsByCompanyIdAndSeriesAndDocumentNumber(
                        request.companyId(),
                        request.series(),
                        request.documentNumber()
                )) {

            throw new IllegalArgumentException(
                    "Document already exists"
            );
        }

        Document document = new Document(
                UUID.randomUUID(),
                request.companyId(),
                request.customerId(),
                request.externalId(),
                request.documentNumber(),
                request.series(),
                request.documentType(),
                request.documentDate(),
                request.source(),
                request.currency()
        );

        for (DocumentLineRequest lineRequest : request.lines()) {

            DocumentLine line = new DocumentLine(
                    UUID.randomUUID(),
                    lineRequest.lineNumber(),
                    lineRequest.productCode(),
                    lineRequest.description(),
                    lineRequest.quantity(),
                    lineRequest.unitPrice(),
                    lineRequest.discountAmount(),
                    lineRequest.taxRate()
            );

            document.addLine(line);
        }

        return DocumentResponse.from(
                documentRepository.save(document)
        );
    }
}