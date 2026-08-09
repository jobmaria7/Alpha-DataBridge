package com.alphadatabridge.backend.company.domain;

import java.time.OffsetDateTime;
import java.util.UUID;

import jakarta.persistence.*;
import lombok.Getter;

@Entity
@Table(name = "companies")
@Getter
public class Company {

    @Id
    private UUID id;

    @Column(name = "legal_name", nullable = false)
    private String legalName;

    @Column(name = "trade_name")
    private String tradeName;

    @Column(name = "tax_number", nullable = false, unique = true)
    private String taxNumber;

    private String email;

    private String phone;

    @Column(nullable = false)
    private boolean active;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;

    protected Company() {
        // Aqui entraa JPA
    }

    public Company(
            UUID id,
            String legalName,
            String tradeName,
            String taxNumber,
            String email,
            String phone
    ) {
        this.id = id;
        this.legalName = legalName;
        this.tradeName = tradeName;
        this.taxNumber = taxNumber;
        this.email = email;
        this.phone = phone;
        this.active = true;
        this.createdAt = OffsetDateTime.now();
        this.updatedAt = OffsetDateTime.now();
    }

}
