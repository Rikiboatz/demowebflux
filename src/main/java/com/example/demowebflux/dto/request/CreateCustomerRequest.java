package com.example.demowebflux.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record CreateCustomerRequest(
        @NotNull(message = "firstName is required not null")
        @NotBlank(message = "firstName is required")
        String firstName,
        @NotNull(message = "lastName is required not null")
        @NotBlank(message = "lastName is required")
        String lastName,
        @NotNull(message = "email is required not null")
        @NotBlank(message = "email is required")
        @Email(message = "email is not valid")
        String email,
        String mobileNo,
        String address
) {}
