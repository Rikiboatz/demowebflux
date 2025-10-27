package com.example.demowebflux.dto.response;

import com.example.demowebflux.model.Customer;

import java.time.format.DateTimeFormatter;

public record CustomerResponse(
        Long customerId,
        String customerName,
        String email,
        String mobileNo,
        String address,
        String active,
        String createAt
) {
    public static CustomerResponse from(Customer customer) {
        return new CustomerResponse(
                customer.getId(),
                customer.getFirstName() +" "+ customer.getLastName(),
                customer.getEmail(),
                customer.getMobileNo(),
                customer.getAddress(),
                customer.isActive() ? "Active" : "Inactive",
                customer.getCreateAt().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"))
        );
    }
}
