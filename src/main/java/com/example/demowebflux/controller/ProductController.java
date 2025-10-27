package com.example.demowebflux.controller;

import com.example.demowebflux.dto.response.ProductResponse;
import com.example.demowebflux.dto.request.CreateProductRequest;
import com.example.demowebflux.dto.request.SearchProductFilterRequest;
import com.example.demowebflux.model.Product;
import com.example.demowebflux.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/product")
public class ProductController {
    @Autowired
    private ProductService productService;

    @PostMapping("/created")
    public Mono<ProductResponse> createProduct(@Valid @RequestBody CreateProductRequest request,
                                                  @RequestHeader("X-Username") String username) {
        return productService.createProduct(request, username);
    }

    @PostMapping("/search")
    public Flux<ProductResponse> getByProductNumber(@RequestBody SearchProductFilterRequest filterRequest) {
        return productService.searchProduct(filterRequest);
    }

    @GetMapping("/name/{name}")
    public Mono<ResponseEntity<Product>> getByProductName(@PathVariable("name") String name) {
        return null;
    }

    @GetMapping("/type/{type}")
    public Flux<ResponseEntity<Product>> getByProductType(@PathVariable("type") String type) {
        return null;
    }

    @GetMapping("/generatenumber")
    public Mono<String> generateProductNumber() {
        return productService.generateProductNumber();
    }
}
