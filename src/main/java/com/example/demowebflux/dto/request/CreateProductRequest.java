package com.example.demowebflux.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateProductRequest(
        @NotNull(message = "productNumber is required")
        @NotBlank(message = "productNumber is required")
        String productNumber,
        @NotNull(message = "productName is required")
        @NotBlank(message = "productName is required")
        String productName,
        @NotNull(message = "productType is required")
        @NotBlank(message = "productType is required")
        String productType,
        String color,
        @NotNull(message = "price is required")
        @NotBlank(message = "price is required")
        String price
) {}
