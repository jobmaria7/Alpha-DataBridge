package com.alphadatabridge.backend.auth.interfaces.rest.dto;

public record CurrentUserResponse(
        String id,
        String username,
        String email,
        String firstName,
        String lastName
) {
}
