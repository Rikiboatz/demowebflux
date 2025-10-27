package com.example.demowebflux.dto.request;

import com.example.demowebflux.dto.Pagination;

public record SearchProductFilterRequest(
        Long id,
        String productNumber,
        String productName,
        String productType,
        String price,
        Pagination pagination
) {}
