package com.example.demowebflux.service;

import com.example.demowebflux.dto.CustomerFilter;
import com.example.demowebflux.dto.request.CreateCustomerRequest;
import com.example.demowebflux.dto.response.CustomerResponse;
import com.example.demowebflux.model.Customer;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface CustomerService {

    Mono<Customer> create(CreateCustomerRequest request, String username);
    Mono<Customer> getCustomer(Long id);
    Flux<CustomerResponse> searchCustomer(CustomerFilter f);
}
