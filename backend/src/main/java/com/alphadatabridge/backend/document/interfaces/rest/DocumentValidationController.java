package com.alphadatabridge.backend.document.interfaces.rest;

import com.alphadatabridge.backend.document.application.ValidateDocumentService;
import com.alphadatabridge.backend.document.domain.validation.DocumentValidationResult;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/documents")
public class DocumentValidationController {

    private final ValidateDocumentService validateDocumentService;

    public DocumentValidationController(
            ValidateDocumentService validateDocumentService
    ) {
        this.validateDocumentService = validateDocumentService;
    }

    @PostMapping("/{id}/validate")
    public DocumentValidationResult validate(
            @PathVariable UUID id
    ) {
        return validateDocumentService.execute(id);
    }
}
