package com.alphadatabridge.backend.company.interfaces.rest;

import com.alphadatabridge.backend.company.application.CreateCompanyService;
import com.alphadatabridge.backend.company.interfaces.rest.dto.CompanyResponse;
import com.alphadatabridge.backend.company.interfaces.rest.dto.CreateCompanyRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/companies")
public class CompanyController {

    private final CreateCompanyService createCompanyService;

    public CompanyController(CreateCompanyService createCompanyService) {
        this.createCompanyService = createCompanyService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CompanyResponse create(
            @Valid @RequestBody CreateCompanyRequest request
    ) {
        return createCompanyService.execute(request);
    }
}