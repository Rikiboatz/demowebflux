package com.example.demowebflux.controller;

import com.example.demowebflux.dto.request.CreateCustomerRequest;
import com.example.demowebflux.dto.CustomerFilter;
import com.example.demowebflux.dto.response.CustomerResponse;
import com.example.demowebflux.model.Customer;
import com.example.demowebflux.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {
    @Autowired
    private CustomerService customerService;

    @PostMapping("/created")
    public Mono<Customer> createCustomer(@Valid @RequestBody CreateCustomerRequest request,
                                         @RequestHeader("X-Username") String username) {
        return customerService.create(request, username);
    }

    @GetMapping("/get/{id}")
    public Mono<Customer> getCustomerByID(@PathVariable("id") Long id) {
        return customerService.getCustomer(id);
    }

    @PostMapping("/search")
    public Flux<CustomerResponse> searchCustomer(@RequestBody CustomerFilter f) {
        return customerService.searchCustomer(f);
    }
}
