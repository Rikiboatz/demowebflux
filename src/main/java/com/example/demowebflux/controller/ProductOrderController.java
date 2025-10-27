package com.example.demowebflux.controller;

import com.example.demowebflux.dto.request.CreateOrderRequest;
import com.example.demowebflux.dto.response.CreateOrderResponse;
import com.example.demowebflux.dto.response.OrderProductResponse;
import com.example.demowebflux.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/orders")
public class ProductOrderController {
    @Autowired
    private OrderService orderService;

    @PostMapping("/created")
    public Mono<ResponseEntity<CreateOrderResponse>> createProductOrder(@Valid @RequestBody CreateOrderRequest request,
                                                                        @RequestHeader("X-Username") String username) {
        return orderService.createOrderProduct(request, username);
    }

    @GetMapping("/{orderId}")
    public Mono<ResponseEntity<OrderProductResponse>> getProductOrderByOrderId(@PathVariable("orderId") String orderId) {
        return orderService.getOrderProduct(orderId);
    }
}
