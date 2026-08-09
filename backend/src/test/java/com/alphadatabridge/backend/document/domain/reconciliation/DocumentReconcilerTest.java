package com.alphadatabridge.backend.document.domain.reconciliation;

import com.alphadatabridge.backend.document.domain.Document;
import com.alphadatabridge.backend.document.domain.DocumentLine;
import com.alphadatabridge.backend.document.domain.DocumentSource;
import com.alphadatabridge.backend.document.domain.DocumentType;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class DocumentReconcilerTest {

        private final DocumentReconciler reconciler = new DocumentReconciler();

        @Test
        void shouldMatchEquivalentDocuments() {

                Document expected = createDocument();

                Document actual = createDocument();

                ReconciliationResult result = reconciler.reconcile(expected, actual);

                assertEquals(
                                ReconciliationStatus.MATCHED,
                                result.status());

                assertTrue(result.differences().isEmpty());
        }

        @Test
        void shouldRejectDifferentTotalAmount() {

                Document expected = createDocument();

                Document actual = createDocument();

                actual.addLine(new DocumentLine(
                                UUID.randomUUID(),
                                2,
                                "EXTRA-001",
                                "Linha adicional",
                                new BigDecimal("1"),
                                new BigDecimal("10000"),
                                BigDecimal.ZERO,
                                new BigDecimal("14")));

                ReconciliationResult result = reconciler.reconcile(expected, actual);

                assertEquals(
                                ReconciliationStatus.MISMATCHED,
                                result.status());

                assertTrue(
                                result.differences()
                                                .stream()
                                                .anyMatch(d -> d.field().equals("totalAmount")));
        }

        @Test
        void shouldRejectDifferentCustomer() {

                Document expected = createDocument();

                Document actual = new Document(
                                UUID.randomUUID(),
                                expected.getCompanyId(),
                                UUID.fromString(
                                                "11111111-1111-1111-1111-111111111111"),
                                "ERP-001",
                                "FT-2026-RECON-001",
                                "2026",
                                DocumentType.INVOICE,
                                LocalDate.of(2026, 8, 9),
                                DocumentSource.IMPORT,
                                "AOA");

                actual.addLine(
                                new DocumentLine(
                                                UUID.randomUUID(),
                                                1,
                                                "CONS-001",
                                                "Consultoria",
                                                new BigDecimal("2"),
                                                new BigDecimal("150000"),
                                                BigDecimal.ZERO,
                                                new BigDecimal("14")));

                ReconciliationResult result = reconciler.reconcile(expected, actual);

                assertEquals(
                                ReconciliationStatus.MISMATCHED,
                                result.status());

                assertTrue(
                                result.differences()
                                                .stream()
                                                .anyMatch(d -> d.field().equals("customerId")));
        }

        private Document createDocument() {

                Document document = new Document(
                                UUID.randomUUID(),
                                UUID.fromString(
                                                "c5f60e07-80d7-4ff6-9f8d-490a1103b0db"),
                                UUID.fromString(
                                                "fbc72fe6-5615-4cef-8c25-0af902819606"),
                                "ERP-001",
                                "FT-2026-RECON-001",
                                "2026",
                                DocumentType.INVOICE,
                                LocalDate.of(2026, 8, 9),
                                DocumentSource.IMPORT,
                                "AOA");

                document.addLine(
                                new DocumentLine(
                                                UUID.randomUUID(),
                                                1,
                                                "CONS-001",
                                                "Consultoria",
                                                new BigDecimal("2"),
                                                new BigDecimal("150000"),
                                                BigDecimal.ZERO,
                                                new BigDecimal("14")));

                return document;
        }
}
