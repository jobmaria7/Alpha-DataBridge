package com.alphadatabridge.backend.customer.application;

import com.alphadatabridge.backend.customer.domain.Customer;
import com.alphadatabridge.backend.customer.infrastructure.CustomerRepository;
import com.alphadatabridge.backend.customer.interfaces.rest.dto.CreateCustomerRequest;
import com.alphadatabridge.backend.customer.interfaces.rest.dto.CustomerResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class CreateCustomerService {

    private final CustomerRepository customerRepository;

    public CreateCustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Transactional
    public CustomerResponse execute(CreateCustomerRequest request) {

        if (customerRepository.existsByCompanyIdAndTaxNumber(
                request.companyId(),
                request.taxNumber()
        )) {
            throw new IllegalArgumentException(
                    "Customer already exists for this company"
            );
        }

        Customer customer = new Customer(
                UUID.randomUUID(),
                request.companyId(),
                request.taxNumber(),
                request.name(),
                request.email(),
                request.phone()
        );

        return CustomerResponse.from(
                customerRepository.save(customer)
        );
    }
}