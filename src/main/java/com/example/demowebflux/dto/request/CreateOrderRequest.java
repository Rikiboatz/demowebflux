package com.example.demowebflux.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateOrderRequest(
        @NotNull
        @NotBlank(message = "customerId is required")
        String customerId,
        @NotNull
        @NotBlank(message = "productId is required")
        String productId,
        @NotNull
        @NotBlank(message = "quantity is required")
        String quantity
) {}
