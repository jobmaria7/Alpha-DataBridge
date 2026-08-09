package com.alphadatabridge.backend.document.application;

import com.alphadatabridge.backend.document.interfaces.rest.dto.CreateDocumentRequest;
import com.alphadatabridge.backend.document.interfaces.rest.dto.DocumentResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Service
public class ImportDocumentService {

    private final ObjectMapper objectMapper;
    private final CreateDocumentService createDocumentService;

    public ImportDocumentService(
            ObjectMapper objectMapper,
            CreateDocumentService createDocumentService
    ) {
        this.objectMapper = objectMapper;
        this.createDocumentService = createDocumentService;
    }

    @Transactional
    public DocumentResponse execute(Path file) {

        try {
            String json = Files.readString(file);

            CreateDocumentRequest request =
                    objectMapper.readValue(json, CreateDocumentRequest.class);

            return createDocumentService.execute(request);

        } catch (IOException e) {
            throw new IllegalArgumentException(
                    "Could not read document import file",
                    e
            );
        }
    }
}
