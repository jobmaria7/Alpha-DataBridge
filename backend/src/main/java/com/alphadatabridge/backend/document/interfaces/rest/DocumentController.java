package com.alphadatabridge.backend.document.interfaces.rest;

import com.alphadatabridge.backend.document.application.CreateDocumentService;
import com.alphadatabridge.backend.document.application.GetDocumentService;
import com.alphadatabridge.backend.document.application.ListDocumentsService;
import com.alphadatabridge.backend.document.domain.DocumentStatus;
import com.alphadatabridge.backend.document.domain.DocumentType;
import com.alphadatabridge.backend.document.interfaces.rest.dto.CreateDocumentRequest;
import com.alphadatabridge.backend.document.interfaces.rest.dto.DocumentFilterRequest;
import com.alphadatabridge.backend.document.interfaces.rest.dto.DocumentPageResponse;
import com.alphadatabridge.backend.document.interfaces.rest.dto.DocumentResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/documents")
public class DocumentController {

    private final CreateDocumentService createDocumentService;
    private final GetDocumentService getDocumentService;
    private final ListDocumentsService listDocumentsService;

    public DocumentController(
            CreateDocumentService createDocumentService,
            GetDocumentService getDocumentService,
            ListDocumentsService listDocumentsService) {
        this.createDocumentService = createDocumentService;
        this.getDocumentService = getDocumentService;
        this.listDocumentsService = listDocumentsService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DocumentResponse create(
            @Valid @RequestBody CreateDocumentRequest request) {
        return createDocumentService.execute(request);
    }

    @GetMapping("/{id}")
    public DocumentResponse findById(
            @PathVariable UUID id) {
        return getDocumentService.execute(id);
    }

    @GetMapping
    public DocumentPageResponse findAll(
            @RequestParam(required = false) UUID companyId,
            @RequestParam(required = false) UUID customerId,
            @RequestParam(required = false) DocumentType documentType,
            @RequestParam(required = false) DocumentStatus status,
            @RequestParam(required = false) String documentNumber,
            @RequestParam(required = false) String series,
            @PageableDefault(size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        DocumentFilterRequest filter = new DocumentFilterRequest(
                companyId,
                customerId,
                documentType,
                status,
                documentNumber,
                series);

        return listDocumentsService.execute(filter, pageable);
    }
}