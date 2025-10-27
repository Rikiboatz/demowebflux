package com.example.demowebflux.repository;

import com.example.demowebflux.model.Product;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import reactor.core.publisher.Mono;

public interface ProductRepository extends R2dbcRepository<Product, Long> {
    Mono<Product> findByProductNumber(String productNumber);
}