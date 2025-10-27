package com.example.demowebflux.dto;

public record CustomerFilter(
        String firstName,
        String lastName,
        String email,
        String mobileNo,
        Integer active,
        Pagination pagination
) {}
