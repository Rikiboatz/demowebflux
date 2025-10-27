package com.example.demowebflux.repository;

import com.example.demowebflux.model.Order;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface OrderRepository extends R2dbcRepository<Order, String> {
    @Query("SELECT * FROM orders WHERE customer_id =:customerId AND product_id =:productId ORDER BY create_at DESC")
    Flux<Order> findByCustomerIdAndProductId(Long customerId, Long productId);

    Mono<Order> findByOrderId(String orderId);
}
