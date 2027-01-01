
package com.queueless.backend.dto;

public record ServiceResponse(
    Long id,
    String name,
    String description,
    boolean active
) {}