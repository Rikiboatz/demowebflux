package com.example.demowebflux.service.impl;

import com.example.demowebflux.dto.request.CreateOrderRequest;
import com.example.demowebflux.dto.response.CreateOrderResponse;
import com.example.demowebflux.dto.response.OrderProductResponse;
import com.example.demowebflux.exception.CustomErrorException;
import com.example.demowebflux.exception.NotFoundException;
import com.example.demowebflux.model.Customer;
import com.example.demowebflux.model.Order;
import com.example.demowebflux.model.Product;
import com.example.demowebflux.repository.CustomerRepository;
import com.example.demowebflux.repository.OrderRepository;
import com.example.demowebflux.repository.ProductRepository;
import com.example.demowebflux.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Date;

@Service
public class OrderServiceImpl implements OrderService {
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private ProductRepository productRepository;

    @Override
    public Mono<ResponseEntity<CreateOrderResponse>> createOrderProduct(CreateOrderRequest request, String username) {
        return this.checkOrderExists(request.customerId(), request.productId()).flatMap(exists -> {
            if (!exists) {
                var orderId = this.generateOrderId();
                System.out.println("Order id : " + orderId);
                Order order = Order.builder()
                        .orderId(orderId)
                        .customerId(Long.parseLong(request.customerId()))
                        .productId(Long.parseLong(request.productId()))
                        .quantity(Integer.parseInt(request.quantity()))
                        .createBy(username)
                        .createAt(LocalDateTime.now())
                        .build();
                return orderRepository.save(order).flatMap(o -> {
                    CreateOrderResponse response = new CreateOrderResponse(o.getOrderId());
                    return Mono.just(ResponseEntity.ok(response));
                });
            } else {
                return Mono.error(new CustomErrorException("Order already created."));
            }
        });
    }

    @Override
    public Mono<ResponseEntity<OrderProductResponse>> getOrderProduct(String orderId) {
        return orderRepository.findByOrderId(orderId)
                .zipWhen(order -> customerRepository.findById(order.getCustomerId()))
                .zipWhen(tuple -> productRepository.findById(tuple.getT1().getProductId()))
                .map(tuple -> {
                    Order order = tuple.getT1().getT1();
                    Customer customer = tuple.getT1().getT2();
                    Product product = tuple.getT2();
                    return ResponseEntity.ok(OrderProductResponse.from(order, customer, product));
                })
                .switchIfEmpty(Mono.error(new NotFoundException("Order not found.")));
    }

    private Mono<Boolean> checkOrderExists(String customerId, String productId) {
        return orderRepository.findByCustomerIdAndProductId(Long.parseLong(customerId),
                Long.parseLong(productId)).hasElements();
    }

    private String generateOrderId() {
        Date date = new Date();
        SimpleDateFormat formatter = new SimpleDateFormat("yyMMddHHmmssSSS");
        return "ODR" + formatter.format(date);
    }
}
