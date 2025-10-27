package com.example.demowebflux.dto.response;

import com.example.demowebflux.model.Product;

import java.time.format.DateTimeFormatter;

public record ProductResponse(
        Long productId,
        String productNumber,
        String productName,
        String productType,
        String color,
        Double price,
        String createAt
) {
    public static ProductResponse from(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getProductNumber(),
                product.getProductName(),
                product.getProductType(),
                product.getColor(),
                product.getPrice(),
                product.getCreateAt().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"))
        );
    }
}
