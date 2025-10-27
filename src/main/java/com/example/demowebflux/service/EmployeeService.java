package com.example.demowebflux.service;

import com.example.demowebflux.dto.EmployeeRequest;
import com.example.demowebflux.dto.EmployeeResponse;
import com.example.demowebflux.model.Employee;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface EmployeeService {

    Mono<EmployeeResponse> createEmployee(EmployeeRequest request, String user);
    Mono<EmployeeResponse> getById(String id);
    Flux<EmployeeResponse> getAllEmployee();
    Mono<EmployeeResponse> updateEmployee(String id, EmployeeRequest request, String user);
    Mono<Void> deleteEmployee(String id, String user);
    EmployeeResponse toResponse(Employee employee);
}
