package com.alphadatabridge.backend.customer.domain;

import jakarta.persistence.*;
import lombok.Getter;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "customers")
@Getter
public class Customer {

    @Id
    private UUID id;

    @Column(name = "company_id", nullable = false)
    private UUID companyId;

    @Column(name = "tax_number", nullable = false)
    private String taxNumber;

    @Column(nullable = false)
    private String name;

    private String email;

    private String phone;

    @Column(nullable = false)
    private boolean active;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;

    protected Customer() {
    }

    public Customer(
            UUID id,
            UUID companyId,
            String taxNumber,
            String name,
            String email,
            String phone
    ) {
        this.id = id;
        this.companyId = companyId;
        this.taxNumber = taxNumber;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.active = true;
        this.createdAt = OffsetDateTime.now();
        this.updatedAt = OffsetDateTime.now();
    }
}