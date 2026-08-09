package com.alphadatabridge.backend.document.interfaces.rest.dto;

import org.springframework.data.domain.Page;

import java.util.List;

public record DocumentPageResponse(
        List<DocumentResponse> content,
        int page,
        int size,
        long totalElements,
        int totalPages,
        boolean first,
        boolean last
) {

    public static DocumentPageResponse from(Page<DocumentResponse> page) {
        return new DocumentPageResponse(
                page.getContent(),
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.isFirst(),
                page.isLast()
        );
    }
}