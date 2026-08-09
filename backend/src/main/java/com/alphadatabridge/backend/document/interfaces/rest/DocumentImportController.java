package com.alphadatabridge.backend.document.interfaces.rest;

import com.alphadatabridge.backend.document.application.ImportDocumentService;
import com.alphadatabridge.backend.document.interfaces.rest.dto.DocumentResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;

@RestController
@RequestMapping("/api/v1/documents")
public class DocumentImportController {

    private final ImportDocumentService importDocumentService;

    public DocumentImportController(
            ImportDocumentService importDocumentService
    ) {
        this.importDocumentService = importDocumentService;
    }

    @PostMapping(
            value = "/import",
            consumes = "multipart/form-data"
    )
    @ResponseStatus(HttpStatus.CREATED)
    public DocumentResponse importDocument(
            @RequestParam("file") MultipartFile file
    ) {

        if (file.isEmpty()) {
            throw new IllegalArgumentException(
                    "Import file cannot be empty"
            );
        }

        try {
            Path tempFile = Files.createTempFile(
                    "alpha-document-import-",
                    ".json"
            );

            file.transferTo(tempFile);

            try {
                return importDocumentService.execute(tempFile);
            } finally {
                Files.deleteIfExists(tempFile);
            }

        } catch (Exception e) {
            if (e instanceof IllegalArgumentException illegalArgumentException) {
                throw illegalArgumentException;
            }

            throw new IllegalArgumentException(
                    "Could not process document import",
                    e
            );
        }
    }
}
