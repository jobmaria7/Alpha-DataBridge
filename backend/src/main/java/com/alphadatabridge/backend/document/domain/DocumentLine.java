package com.alphadatabridge.backend.document.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.UUID;

@Entity
@Table(name = "document_lines")
@Getter
public class DocumentLine {

    @Id
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "document_id", nullable = false)
    private Document document;

    @Column(name = "line_number", nullable = false)
    private Integer lineNumber;

    @Column(name = "product_code")
    private String productCode;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal quantity;

    @Column(name = "unit_price", nullable = false, precision = 19, scale = 4)
    private BigDecimal unitPrice;

    @Column(name = "discount_amount", nullable = false, precision = 19, scale = 2)
    private BigDecimal discountAmount;

    @Column(name = "tax_rate", nullable = false, precision = 5, scale = 2)
    private BigDecimal taxRate;

    @Column(name = "tax_amount", nullable = false, precision = 19, scale = 2)
    private BigDecimal taxAmount;

    @Column(name = "total_amount", nullable = false, precision = 19, scale = 2)
    private BigDecimal totalAmount;

    protected DocumentLine() {
    }

    public DocumentLine(
            UUID id,
            Integer lineNumber,
            String productCode,
            String description,
            BigDecimal quantity,
            BigDecimal unitPrice,
            BigDecimal discountAmount,
            BigDecimal taxRate
    ) {
        this.id = id;
        this.lineNumber = lineNumber;
        this.productCode = productCode;
        this.description = description;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.discountAmount = discountAmount;
        this.taxRate = taxRate;

        calculateAmounts();
    }

    void assignTo(Document document) {
        this.document = document;
    }

    private void calculateAmounts() {
        BigDecimal gross = quantity
                .multiply(unitPrice);

        BigDecimal net = gross
                .subtract(discountAmount);

        this.taxAmount = net
                .multiply(taxRate)
                .divide(
                        BigDecimal.valueOf(100),
                        2,
                        RoundingMode.HALF_UP
                );

        this.totalAmount = net
                .add(this.taxAmount)
                .setScale(2, RoundingMode.HALF_UP);
    }
}