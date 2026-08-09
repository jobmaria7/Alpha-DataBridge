package com.alphadatabridge.backend.document.domain.validation;

import com.alphadatabridge.backend.document.domain.Document;
import org.springframework.stereotype.Component;
import com.alphadatabridge.backend.document.domain.DocumentLine;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Component
public class DocumentValidator {

    public DocumentValidationResult validate(Document document) {

        List<DocumentValidationError> errors = new ArrayList<>();

        validateLines(document, errors);
        validateTotals(document, errors);

        if (errors.isEmpty()) {
            return DocumentValidationResult.success();
        }

        return DocumentValidationResult.invalid(errors);
    }

    private void validateLines(
            Document document,
            List<DocumentValidationError> errors
    ) {

        List<DocumentLine> lines = document.getLines();

        if (lines == null || lines.isEmpty()) {
            errors.add(new DocumentValidationError(
                    "EMPTY_DOCUMENT_LINES",
                    "lines",
                    "Document must contain at least one line"
            ));
            return;
        }

        Set<Integer> lineNumbers = new HashSet<>();

        for (int index = 0; index < lines.size(); index++) {

            DocumentLine line = lines.get(index);

            String prefix = "lines[" + index + "]";

            if (line.getLineNumber() == null
                    || line.getLineNumber() <= 0) {

                errors.add(new DocumentValidationError(
                        "INVALID_LINE_NUMBER",
                        prefix + ".lineNumber",
                        "Line number must be greater than zero"
                ));

            } else if (!lineNumbers.add(line.getLineNumber())) {

                errors.add(new DocumentValidationError(
                        "DUPLICATE_LINE_NUMBER",
                        prefix + ".lineNumber",
                        "Line number is duplicated"
                ));
            }

            if (line.getDescription() == null
                    || line.getDescription().isBlank()) {

                errors.add(new DocumentValidationError(
                        "EMPTY_LINE_DESCRIPTION",
                        prefix + ".description",
                        "Line description is required"
                ));
            }

            if (line.getQuantity() == null
                    || line.getQuantity().compareTo(BigDecimal.ZERO) <= 0) {

                errors.add(new DocumentValidationError(
                        "INVALID_QUANTITY",
                        prefix + ".quantity",
                        "Quantity must be greater than zero"
                ));
            }

            if (line.getUnitPrice() == null
                    || line.getUnitPrice().compareTo(BigDecimal.ZERO) < 0) {

                errors.add(new DocumentValidationError(
                        "INVALID_UNIT_PRICE",
                        prefix + ".unitPrice",
                        "Unit price cannot be negative"
                ));
            }

            if (line.getDiscountAmount() == null
                    || line.getDiscountAmount().compareTo(BigDecimal.ZERO) < 0) {

                errors.add(new DocumentValidationError(
                        "INVALID_DISCOUNT",
                        prefix + ".discountAmount",
                        "Discount cannot be negative"
                ));
            }

            if (line.getTaxRate() == null
                    || line.getTaxRate().compareTo(BigDecimal.ZERO) < 0
                    || line.getTaxRate().compareTo(BigDecimal.valueOf(100)) > 0) {

                errors.add(new DocumentValidationError(
                        "INVALID_TAX_RATE",
                        prefix + ".taxRate",
                        "Tax rate must be between 0 and 100"
                ));
            }

            validateLineDiscount(line, prefix, errors);
        }
    }

    private void validateLineDiscount(
            DocumentLine line,
            String prefix,
            List<DocumentValidationError> errors
    ) {

        if (line.getQuantity() == null
                || line.getUnitPrice() == null
                || line.getDiscountAmount() == null) {
            return;
        }

        BigDecimal gross = line.getQuantity()
                .multiply(line.getUnitPrice());

        if (line.getDiscountAmount().compareTo(gross) > 0) {

            errors.add(new DocumentValidationError(
                    "DISCOUNT_EXCEEDS_GROSS",
                    prefix + ".discountAmount",
                    "Discount cannot exceed gross line amount"
            ));
        }
    }

    private void validateTotals(
            Document document,
            List<DocumentValidationError> errors
    ) {

        BigDecimal calculatedSubtotal = BigDecimal.ZERO;
        BigDecimal calculatedDiscount = BigDecimal.ZERO;
        BigDecimal calculatedTax = BigDecimal.ZERO;
        BigDecimal calculatedTotal = BigDecimal.ZERO;

        for (DocumentLine line : document.getLines()) {

            if (line.getQuantity() == null
                    || line.getUnitPrice() == null
                    || line.getDiscountAmount() == null
                    || line.getTaxAmount() == null
                    || line.getTotalAmount() == null) {
                continue;
            }

            BigDecimal gross = line.getQuantity()
                    .multiply(line.getUnitPrice());

            BigDecimal net = gross
                    .subtract(line.getDiscountAmount());

            calculatedSubtotal = calculatedSubtotal.add(net);
            calculatedDiscount = calculatedDiscount.add(
                    line.getDiscountAmount()
            );
            calculatedTax = calculatedTax.add(
                    line.getTaxAmount()
            );
            calculatedTotal = calculatedTotal.add(
                    line.getTotalAmount()
            );
        }

        if (document.getSubtotal() == null
                || document.getSubtotal().compareTo(calculatedSubtotal) != 0) {

            errors.add(new DocumentValidationError(
                    "SUBTOTAL_MISMATCH",
                    "subtotal",
                    "Document subtotal does not match its lines"
            ));
        }

        if (document.getDiscountAmount() == null
                || document.getDiscountAmount().compareTo(calculatedDiscount) != 0) {

            errors.add(new DocumentValidationError(
                    "DISCOUNT_TOTAL_MISMATCH",
                    "discountAmount",
                    "Document discount does not match its lines"
            ));
        }

        if (document.getTaxAmount() == null
                || document.getTaxAmount().compareTo(calculatedTax) != 0) {

            errors.add(new DocumentValidationError(
                    "TAX_TOTAL_MISMATCH",
                    "taxAmount",
                    "Document tax does not match its lines"
            ));
        }

        if (document.getTotalAmount() == null
                || document.getTotalAmount().compareTo(calculatedTotal) != 0) {

            errors.add(new DocumentValidationError(
                    "TOTAL_AMOUNT_MISMATCH",
                    "totalAmount",
                    "Document total does not match its lines"
            ));
        }
    }
}
