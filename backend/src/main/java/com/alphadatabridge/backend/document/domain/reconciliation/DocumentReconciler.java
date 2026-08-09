package com.alphadatabridge.backend.document.domain.reconciliation;

import org.springframework.stereotype.Component;

import com.alphadatabridge.backend.document.domain.Document;
import com.alphadatabridge.backend.document.domain.DocumentLine;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Component
public class DocumentReconciler {

    public ReconciliationResult reconcile(
            Document expected,
            Document actual
    ) {

        List<ReconciliationDifference> differences =
                new ArrayList<>();

        compareDocumentFields(expected, actual, differences);
        compareLines(expected, actual, differences);

        if (differences.isEmpty()) {
            return ReconciliationResult.matched();
        }

        return ReconciliationResult.mismatched(differences);
    }

    private void compareDocumentFields(
            Document expected,
            Document actual,
            List<ReconciliationDifference> differences
    ) {

        compare(
                "companyId",
                expected.getCompanyId(),
                actual.getCompanyId(),
                differences
        );

        compare(
                "customerId",
                expected.getCustomerId(),
                actual.getCustomerId(),
                differences
        );

        compare(
                "documentNumber",
                expected.getDocumentNumber(),
                actual.getDocumentNumber(),
                differences
        );

        compare(
                "series",
                expected.getSeries(),
                actual.getSeries(),
                differences
        );

        compare(
                "documentType",
                expected.getDocumentType(),
                actual.getDocumentType(),
                differences
        );

        compare(
                "documentDate",
                expected.getDocumentDate(),
                actual.getDocumentDate(),
                differences
        );

        compare(
                "currency",
                expected.getCurrency(),
                actual.getCurrency(),
                differences
        );

        compare(
                "subtotal",
                expected.getSubtotal(),
                actual.getSubtotal(),
                differences
        );

        compare(
                "discountAmount",
                expected.getDiscountAmount(),
                actual.getDiscountAmount(),
                differences
        );

        compare(
                "taxAmount",
                expected.getTaxAmount(),
                actual.getTaxAmount(),
                differences
        );

        compare(
                "totalAmount",
                expected.getTotalAmount(),
                actual.getTotalAmount(),
                differences
        );
    }

    private void compareLines(
            Document expected,
            Document actual,
            List<ReconciliationDifference> differences
    ) {

        Map<Integer, DocumentLine> expectedLines =
                indexLines(expected);

        Map<Integer, DocumentLine> actualLines =
                indexLines(actual);

        for (Integer lineNumber : expectedLines.keySet()) {

            DocumentLine expectedLine =
                    expectedLines.get(lineNumber);

            DocumentLine actualLine =
                    actualLines.get(lineNumber);

            if (actualLine == null) {
                differences.add(new ReconciliationDifference(
                        "lines[" + lineNumber + "]",
                        "present",
                        "missing",
                        "Expected line is missing from actual document"
                ));

                continue;
            }

            compareLine(
                    lineNumber,
                    expectedLine,
                    actualLine,
                    differences
            );
        }

        for (Integer lineNumber : actualLines.keySet()) {

            if (!expectedLines.containsKey(lineNumber)) {
                differences.add(new ReconciliationDifference(
                        "lines[" + lineNumber + "]",
                        "missing",
                        "present",
                        "Actual document contains an unexpected line"
                ));
            }
        }
    }

    private void compareLine(
            Integer lineNumber,
            DocumentLine expected,
            DocumentLine actual,
            List<ReconciliationDifference> differences
    ) {

        String prefix = "lines[" + lineNumber + "]";

        compare(
                prefix + ".productCode",
                expected.getProductCode(),
                actual.getProductCode(),
                differences
        );

        compare(
                prefix + ".description",
                expected.getDescription(),
                actual.getDescription(),
                differences
        );

        compare(
                prefix + ".quantity",
                expected.getQuantity(),
                actual.getQuantity(),
                differences
        );

        compare(
                prefix + ".unitPrice",
                expected.getUnitPrice(),
                actual.getUnitPrice(),
                differences
        );

        compare(
                prefix + ".discountAmount",
                expected.getDiscountAmount(),
                actual.getDiscountAmount(),
                differences
        );

        compare(
                prefix + ".taxRate",
                expected.getTaxRate(),
                actual.getTaxRate(),
                differences
        );

        compare(
                prefix + ".taxAmount",
                expected.getTaxAmount(),
                actual.getTaxAmount(),
                differences
        );

        compare(
                prefix + ".totalAmount",
                expected.getTotalAmount(),
                actual.getTotalAmount(),
                differences
        );
    }

    private Map<Integer, DocumentLine> indexLines(
            Document document
    ) {

        Map<Integer, DocumentLine> result = new HashMap<>();

        for (DocumentLine line : document.getLines()) {
            result.put(line.getLineNumber(), line);
        }

        return result;
    }

    private void compare(
            String field,
            Object expected,
            Object actual,
            List<ReconciliationDifference> differences
    ) {

        if (!Objects.equals(expected, actual)) {

            differences.add(new ReconciliationDifference(
                    field,
                    String.valueOf(expected),
                    String.valueOf(actual),
                    "Expected value does not match actual value"
            ));
        }
    }
}
