package com.example.demowebflux.dto.response;

import com.example.demowebflux.model.Customer;
import com.example.demowebflux.model.Order;
import com.example.demowebflux.model.Product;

public record OrderProductResponse(
        String orderId,
        Integer quantity,
        CustomerResponse customer,
        ProductResponse product
) {
    public static OrderProductResponse from(Order order, Customer customer, Product product) {
        return new OrderProductResponse(
                order.getOrderId(),
                order.getQuantity(),
                CustomerResponse.from(customer),
                ProductResponse.from(product)
        );
    }
}
