package com.alphadatabridge.backend.document.domain.validation;

import com.alphadatabridge.backend.document.domain.Document;
import com.alphadatabridge.backend.document.domain.DocumentLine;
import com.alphadatabridge.backend.document.domain.DocumentSource;
import com.alphadatabridge.backend.document.domain.DocumentType;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class DocumentValidatorTest {

    private final DocumentValidator validator = new DocumentValidator();

    @Test
    void shouldValidateValidDocument() {

        Document document = createValidDocument();

        DocumentValidationResult result =
                validator.validate(document);

        assertTrue(result.valid());
        assertTrue(result.errors().isEmpty());
    }

    @Test
    void shouldRejectDiscountGreaterThanGross() {

        Document document = new Document(
                UUID.randomUUID(),
                UUID.randomUUID(),
                UUID.randomUUID(),
                "ERP-VALIDATION-001",
                "FT-2026-INVALID-001",
                "2026",
                DocumentType.INVOICE,
                LocalDate.of(2026, 8, 9),
                DocumentSource.IMPORT,
                "AOA"
        );

        DocumentLine line = new DocumentLine(
                UUID.randomUUID(),
                1,
                "TEST-001",
                "Documento invalido",
                BigDecimal.valueOf(2),
                BigDecimal.valueOf(100000),
                BigDecimal.valueOf(250000),
                BigDecimal.valueOf(14)
        );

        document.addLine(line);

        DocumentValidationResult result =
                validator.validate(document);

        assertFalse(result.valid());

        assertTrue(
                result.errors().stream()
                        .anyMatch(error ->
                                error.code().equals("DISCOUNT_EXCEEDS_GROSS")
                        )
        );
    }

    private Document createValidDocument() {

        Document document = new Document(
                UUID.randomUUID(),
                UUID.randomUUID(),
                UUID.randomUUID(),
                "ERP-IMPORT-001",
                "FT-2026-000002",
                "2026",
                DocumentType.INVOICE,
                LocalDate.of(2026, 8, 8),
                DocumentSource.IMPORT,
                "AOA"
        );

        document.addLine(new DocumentLine(
                UUID.randomUUID(),
                1,
                "CONS-002",
                "Consultoria tecnologica",
                BigDecimal.valueOf(2),
                BigDecimal.valueOf(150000),
                BigDecimal.ZERO,
                BigDecimal.valueOf(14)
        ));

        document.addLine(new DocumentLine(
                UUID.randomUUID(),
                2,
                "DEV-002",
                "Desenvolvimento de integracao",
                BigDecimal.ONE,
                BigDecimal.valueOf(250000),
                BigDecimal.valueOf(10000),
                BigDecimal.valueOf(14)
        ));

        return document;
    }
}
