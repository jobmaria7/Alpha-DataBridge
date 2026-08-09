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

class DocumentValidatorRulesTest {

    private final DocumentValidator validator = new DocumentValidator();

    @Test
    void shouldRejectEmptyLines() {
        Document document = baseDocument();

        DocumentValidationResult result = validator.validate(document);

        assertFalse(result.valid());
        assertHasError(result, "EMPTY_DOCUMENT_LINES");
    }

    @Test
    void shouldRejectDuplicateLineNumbers() {
        Document document = baseDocument();

        document.addLine(line(1));
        document.addLine(line(1));

        DocumentValidationResult result = validator.validate(document);

        assertFalse(result.valid());
        assertHasError(result, "DUPLICATE_LINE_NUMBER");
    }

    @Test
    void shouldRejectInvalidQuantity() {
        Document document = baseDocument();

        DocumentLine line = line(1);
        line = new DocumentLine(
                UUID.randomUUID(),
                1,
                "TEST",
                "Produto",
                BigDecimal.ZERO,
                BigDecimal.valueOf(100),
                BigDecimal.ZERO,
                BigDecimal.valueOf(14)
        );

        document.addLine(line);

        DocumentValidationResult result = validator.validate(document);

        assertFalse(result.valid());
        assertHasError(result, "INVALID_QUANTITY");
    }

    @Test
    void shouldRejectNegativeUnitPrice() {
        Document document = baseDocument();

        document.addLine(new DocumentLine(
                UUID.randomUUID(),
                1,
                "TEST",
                "Produto",
                BigDecimal.ONE,
                BigDecimal.valueOf(-100),
                BigDecimal.ZERO,
                BigDecimal.valueOf(14)
        ));

        DocumentValidationResult result = validator.validate(document);

        assertFalse(result.valid());
        assertHasError(result, "INVALID_UNIT_PRICE");
    }

    @Test
    void shouldRejectNegativeDiscount() {
        Document document = baseDocument();

        document.addLine(new DocumentLine(
                UUID.randomUUID(),
                1,
                "TEST",
                "Produto",
                BigDecimal.ONE,
                BigDecimal.valueOf(100),
                BigDecimal.valueOf(-1),
                BigDecimal.valueOf(14)
        ));

        DocumentValidationResult result = validator.validate(document);

        assertFalse(result.valid());
        assertHasError(result, "INVALID_DISCOUNT");
    }

    @Test
    void shouldRejectTaxRateAbove100() {
        Document document = baseDocument();

        document.addLine(new DocumentLine(
                UUID.randomUUID(),
                1,
                "TEST",
                "Produto",
                BigDecimal.ONE,
                BigDecimal.valueOf(100),
                BigDecimal.ZERO,
                BigDecimal.valueOf(101)
        ));

        DocumentValidationResult result = validator.validate(document);

        assertFalse(result.valid());
        assertHasError(result, "INVALID_TAX_RATE");
    }

    @Test
    void shouldRejectEmptyDescription() {
        Document document = baseDocument();

        document.addLine(new DocumentLine(
                UUID.randomUUID(),
                1,
                "TEST",
                "   ",
                BigDecimal.ONE,
                BigDecimal.valueOf(100),
                BigDecimal.ZERO,
                BigDecimal.valueOf(14)
        ));

        DocumentValidationResult result = validator.validate(document);

        assertFalse(result.valid());
        assertHasError(result, "EMPTY_LINE_DESCRIPTION");
    }


    private Document baseDocument() {
        return new Document(
                UUID.randomUUID(),
                UUID.randomUUID(),
                UUID.randomUUID(),
                "TEST",
                "TEST-001",
                "2026",
                DocumentType.INVOICE,
                LocalDate.of(2026, 8, 9),
                DocumentSource.IMPORT,
                "AOA"
        );
    }

    private DocumentLine line(int number) {
        return new DocumentLine(
                UUID.randomUUID(),
                number,
                "TEST",
                "Produto",
                BigDecimal.ONE,
                BigDecimal.valueOf(100),
                BigDecimal.ZERO,
                BigDecimal.valueOf(14)
        );
    }

    private void assertHasError(
            DocumentValidationResult result,
            String code
    ) {
        assertTrue(
                result.errors().stream()
                        .anyMatch(error -> error.code().equals(code)),
                "Expected error: " + code
        );
    }
}
