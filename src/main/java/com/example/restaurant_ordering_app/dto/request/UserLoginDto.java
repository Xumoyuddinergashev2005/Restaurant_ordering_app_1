package com.example.restaurant_ordering_app.dto.request;

import lombok.Builder;

@Builder
public record UserLoginDto(
        String username,
        String password
) {
}