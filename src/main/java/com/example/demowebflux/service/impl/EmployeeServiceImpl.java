package com.example.demowebflux.service.impl;

import com.example.demowebflux.dto.EmployeeRequest;
import com.example.demowebflux.dto.EmployeeResponse;
import com.example.demowebflux.model.Employee;
import com.example.demowebflux.repository.EmployeeRepository;
import com.example.demowebflux.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

// import java.text.SimpleDateFormat;
// import java.util.Date;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public Mono<EmployeeResponse> createEmployee(EmployeeRequest request, String user) {
        return null;
    }

    @Override
    public Mono<EmployeeResponse> getById(String id) {
        return employeeRepository.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Employee not found")))
                .map(this::toResponse);
    }

    @Override
    public Flux<EmployeeResponse> getAllEmployee() {
        return null;
    }

    @Override
    public Mono<EmployeeResponse> updateEmployee(String id, EmployeeRequest request, String user) {
        return null;
    }

    @Override
    public Mono<Void> deleteEmployee(String id, String user) {
        return null;
    }

    @Override
    public EmployeeResponse toResponse(Employee employee) {
        return Optional.ofNullable(employee)
                .map(emp -> EmployeeResponse.builder()
                        .id(emp.getId())
                        .name(emp.getName())
                        .role(emp.getRole())
                        .salary(emp.getSalary())
                        .status(emp.isActive() ? "Active" : "Inactive")
                        .createBy(emp.getCreateBy())
                        .build())
                .orElse(null);
    }

    // private Mono<Boolean> existsByNameAndRole(String name, String role) {
    //     return Mono.just(true).hasElement();
    // }

    // private String generateEmployeeId() {
    //     Date date = new Date();
    //     SimpleDateFormat formatter = new SimpleDateFormat("yyMMddHHmmssSSS");
    //     return formatter.format(date);
    // }
}
