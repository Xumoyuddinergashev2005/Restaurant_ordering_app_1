package com.example.restaurant_ordering_app.dto.response;

import lombok.Builder;

@Builder
public record TokenResponse(
        Long id,
        String token,
        String role
) {
}
