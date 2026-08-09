package com.alphadatabridge.backend.customer.interfaces.rest;

import com.alphadatabridge.backend.customer.application.CreateCustomerService;
import com.alphadatabridge.backend.customer.interfaces.rest.dto.CreateCustomerRequest;
import com.alphadatabridge.backend.customer.interfaces.rest.dto.CustomerResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {

    private final CreateCustomerService createCustomerService;

    public CustomerController(CreateCustomerService createCustomerService) {
        this.createCustomerService = createCustomerService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerResponse create(
            @Valid @RequestBody CreateCustomerRequest request
    ) {
        return createCustomerService.execute(request);
    }
}