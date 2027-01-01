
package com.queueless.backend.dto;

public record AuthResponse(

    String accessToken,
    String tokenType,
    long expiresIn,
    String name,
    String email,
    String role

) {}