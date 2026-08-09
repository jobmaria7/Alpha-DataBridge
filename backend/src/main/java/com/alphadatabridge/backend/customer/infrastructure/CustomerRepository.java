package com.alphadatabridge.backend.customer.infrastructure;

import com.alphadatabridge.backend.customer.domain.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CustomerRepository extends JpaRepository<Customer, UUID> {

    boolean existsByCompanyIdAndTaxNumber(UUID companyId, String taxNumber);
}