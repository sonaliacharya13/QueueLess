
package com.queueless.backend.dto;

import jakarta.validation.constraints.NotNull;

public record ServiceStatusRequest(
    @NotNull(message = "Active status is required")
    Boolean active
) {}
