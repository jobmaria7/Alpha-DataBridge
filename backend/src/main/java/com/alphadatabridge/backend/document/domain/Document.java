package com.alphadatabridge.backend.document.domain;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "documents")
@Getter
public class Document {

    @Id
    private UUID id;

    @Column(name = "company_id", nullable = false)
    private UUID companyId;

    @Column(name = "customer_id", nullable = false)
    private UUID customerId;

    @Column(name = "external_id")
    private String externalId;

    @Column(name = "document_number", nullable = false)
    private String documentNumber;

    @Column(name = "series")
    private String series;

    @Enumerated(EnumType.STRING)
    @Column(name = "document_type", nullable = false)
    private DocumentType documentType;

    @Column(name = "document_date", nullable = false)
    private LocalDate documentDate;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal subtotal;

    @Column(name = "discount_amount", nullable = false, precision = 19, scale = 2)
    private BigDecimal discountAmount;

    @Column(name = "tax_amount", nullable = false, precision = 19, scale = 2)
    private BigDecimal taxAmount;

    @Column(name = "total_amount", nullable = false, precision = 19, scale = 2)
    private BigDecimal totalAmount;

    @Column(nullable = false)
    private String currency;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DocumentSource source;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DocumentStatus status;

    @OneToMany(mappedBy = "document", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<DocumentLine> lines = new ArrayList<>();

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;

    protected Document() {
    }

    public Document(
            UUID id,
            UUID companyId,
            UUID customerId,
            String externalId,
            String documentNumber,
            String series,
            DocumentType documentType,
            LocalDate documentDate,
            DocumentSource source,
            String currency) {
        this.id = id;
        this.companyId = companyId;
        this.customerId = customerId;
        this.externalId = externalId;
        this.documentNumber = documentNumber;
        this.series = series;
        this.documentType = documentType;
        this.documentDate = documentDate;
        this.source = source;
        this.currency = currency;

        this.status = DocumentStatus.IMPORTED;

        this.subtotal = BigDecimal.ZERO;
        this.discountAmount = BigDecimal.ZERO;
        this.taxAmount = BigDecimal.ZERO;
        this.totalAmount = BigDecimal.ZERO;

        this.createdAt = OffsetDateTime.now();
        this.updatedAt = this.createdAt;
    }

    public void addLine(DocumentLine line) {
        if (line == null) {
            throw new IllegalArgumentException("Document line cannot be null");
        }

        line.assignTo(this);
        this.lines.add(line);

        recalculateTotals();
        touch();
    }

    public void removeLine(DocumentLine line) {
        if (line == null) {
            return;
        }

        this.lines.remove(line);

        recalculateTotals();
        touch();
    }

    private void recalculateTotals() {

        BigDecimal calculatedSubtotal = BigDecimal.ZERO;
        BigDecimal calculatedDiscount = BigDecimal.ZERO;
        BigDecimal calculatedTax = BigDecimal.ZERO;
        BigDecimal calculatedTotal = BigDecimal.ZERO;

        for (DocumentLine line : lines) {

            BigDecimal gross = line.getQuantity()
                    .multiply(line.getUnitPrice());

            BigDecimal net = gross
                    .subtract(line.getDiscountAmount());

            calculatedSubtotal = calculatedSubtotal.add(net);

            calculatedDiscount = calculatedDiscount.add(
                    line.getDiscountAmount());

            calculatedTax = calculatedTax.add(
                    line.getTaxAmount());

            calculatedTotal = calculatedTotal.add(
                    line.getTotalAmount());
        }

        this.subtotal = calculatedSubtotal;
        this.discountAmount = calculatedDiscount;
        this.taxAmount = calculatedTax;
        this.totalAmount = calculatedTotal;
    }

    private void touch() {
        this.updatedAt = OffsetDateTime.now();
    }

    public void markAsValidated() {
        ensureImported();

        this.status = DocumentStatus.VALIDATED;
        touch();
    }

    public void markAsRejected() {
        ensureImported();

        this.status = DocumentStatus.REJECTED;
        touch();
    }

    private void ensureImported() {
        if (this.status != DocumentStatus.IMPORTED) {
            throw new IllegalStateException(
                    "Document can only be validated from IMPORTED status");
        }
    }
}