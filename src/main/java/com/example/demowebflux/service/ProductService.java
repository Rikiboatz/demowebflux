package com.example.demowebflux.service;

import com.example.demowebflux.dto.response.ProductResponse;
import com.example.demowebflux.dto.request.CreateProductRequest;
import com.example.demowebflux.dto.request.SearchProductFilterRequest;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductService {
    
    Mono<ProductResponse> createProduct(CreateProductRequest productRequest, String username);
    Flux<ProductResponse> searchProduct(SearchProductFilterRequest filterRequest);
    Mono<String> generateProductNumber();
}
