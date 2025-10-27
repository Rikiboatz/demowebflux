package com.example.demowebflux.service;

import com.example.demowebflux.dto.request.CreateOrderRequest;
import com.example.demowebflux.dto.response.CreateOrderResponse;
import com.example.demowebflux.dto.response.OrderProductResponse;
import org.springframework.http.ResponseEntity;
import reactor.core.publisher.Mono;

public interface OrderService {
    
    Mono<ResponseEntity<CreateOrderResponse>> createOrderProduct(CreateOrderRequest request, String username);
    Mono<ResponseEntity<OrderProductResponse>> getOrderProduct(String orderId);
}
